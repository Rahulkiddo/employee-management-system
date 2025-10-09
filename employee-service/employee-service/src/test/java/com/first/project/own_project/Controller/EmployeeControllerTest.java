package com.first.project.own_project.Controller;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.intThat;
import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.first.project.own_project.DTO.DepartmentDTO;
import com.first.project.own_project.DTO.EmployeeDTO;
import com.first.project.own_project.Model.Employee;
import com.first.project.own_project.Service.EmployeeService;

import org.springframework.security.test.context.support.WithMockUser;
import com.first.project.own_project.Service.KafkaProcuderService;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;

@WebMvcTest(EmployeeController.class)
@AutoConfigureMockMvc
class EmployeeControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private EmployeeService employeeService;
	
	@MockitoBean
	private KafkaProcuderService kafkaProcuderService;

	@Autowired
	private ObjectMapper objectMapper;
	
	
	@Test
	@WithMockUser(roles = "admin")
	void testEmployees() {
		
		List<EmployeeDTO> main = new ArrayList<EmployeeDTO>();
		
		EmployeeDTO dto = new EmployeeDTO();
		
		dto.setEmployeeId(11);
		dto.setFirstName("Test");
		dto.setGrossSalary(10000);
		dto.setDepartmentID(1);
		dto.setDepartmentName("IT");
		
		main.add(dto);
		
		
		EmployeeDTO dto1 = new EmployeeDTO();
		
		dto1.setEmployeeId(10);
		dto1.setFirstName("Test1");
		dto1.setGrossSalary(20000);
		dto1.setDepartmentID(2);
		dto1.setDepartmentName("HR");
		
		main.add(dto1);
		
		EmployeeDTO dto2 = new EmployeeDTO();

		dto2.setEmployeeId(9);
		dto2.setFirstName("Test3");
		dto2.setGrossSalary(30000);
		dto2.setDepartmentID(3);
		dto2.setDepartmentName("Support");
		
		EmployeeDTO dto3 = new EmployeeDTO();

		dto3.setEmployeeId(10);
		dto3.setFirstName("Test4");
		dto3.setGrossSalary(10000);
		dto3.setDepartmentID(3);
		dto3.setDepartmentName("Support");
		
		main.add(dto2);
		main.add(dto3);

		
     double dob =       	 main.stream()

				.map(c -> c.getGrossSalary())
				.mapToInt(v -> v - '0')
				.average()
				.getAsDouble();
     System.out.println(dob);
				
			Map<String, Double> sal =       	 main.stream()

				.collect(Collectors.groupingBy(
						EmployeeDTO::getDepartmentName,
			//			Collectors.maxBy(Comparator.comparingDouble(EmployeeDTO::getGrossSalary))
						Collectors.averagingDouble(EmployeeDTO::getGrossSalary)
						));
			System.out.println(sal);
	}

	@Test
	@WithMockUser(roles = "admin")
	  void testGetAllEmployee() throws Exception {

		EmployeeDTO dto = new EmployeeDTO();
		dto.setEmployeeId(10);
		dto.setFirstName("Rahul");
		dto.setLastName("R");

		when(employeeService.getAllEmployee()).thenReturn(Arrays.asList(dto));

		mockMvc.perform(get("/employee/api/v1").contentType(MediaType.APPLICATION_JSON))
		.andExpect(status().isOk())
				.andExpect(content().json(objectMapper.writeValueAsString(Arrays.asList(dto))));
	}
	
	@Test
	void getAllEmployee_returnUnauthorized() throws Exception {
	    mockMvc.perform(get("/employee/api/v1"))
	        .andExpect(status().isUnauthorized());
	}
	
	@Test
	@WithMockUser(roles = "admin")
	void getAllEmployee_shouldReturnEmptyList() throws Exception {
	    when(employeeService.getAllEmployee()).thenReturn(List.of());

	    mockMvc.perform(get("/employee/api/v1"))
	        .andExpect(status().isOk())
	        .andExpect(content().json("[]"));
	}

	
	@Test
	@WithMockUser(roles = "manager")
	void getAllDepartment_shouldReturnList() throws Exception {
	    DepartmentDTO dept = new DepartmentDTO();
	    dept.setDepartment_name("IT");
	    when(employeeService.getAllDepartment()).thenReturn(List.of(dept));

	    mockMvc.perform(get("/employee/api/v1/allDepartment"))
	        .andExpect(status().isOk())
	        .andExpect(content().json(objectMapper.writeValueAsString(List.of(dept))));
	}
	
	@Test
	void getAllDepartment_shouldReturnUnauthorized() throws Exception {
	    mockMvc.perform(get("/employee/api/v1/allDepartment"))
	        .andExpect(status().isUnauthorized());
	}
	
	@Test
	@WithMockUser(roles = "manager")
	void getAllDepartment_shouldReturnEmptyList() throws Exception {
	    when(employeeService.getAllDepartment()).thenReturn(List.of());

	    mockMvc.perform(get("/employee/api/v1/allDepartment"))
	        .andExpect(status().isOk())
	        .andExpect(content().json("[]"));
	}

	@Test
	@WithMockUser(roles = "admin")
	void getEmployeesByDepartment_shouldReturnList() throws Exception {
	    EmployeeDTO dto = new EmployeeDTO();
	    when(employeeService.getEmployeesByDepartment(1)).thenReturn(List.of(dto));

	    mockMvc.perform(get("/employee/api/v1/by-department/1"))
	        .andExpect(status().isOk())
	        .andExpect(content().json(objectMapper.writeValueAsString(List.of(dto))));
	}
	
	@Test
	void getEmployeesByDepartment_shouldReturnUnauthorized() throws Exception {
	    mockMvc.perform(get("/employee/api/v1/by-department/1"))
	        .andExpect(status().isUnauthorized());
	}

	@Test
	@WithMockUser(roles = "admin")
	void getEmployeesByDepartment_shouldReturnEmptyList() throws Exception {
	    when(employeeService.getEmployeesByDepartment(1)).thenReturn(List.of());

	    mockMvc.perform(get("/employee/api/v1/by-department/1"))
	        .andExpect(status().isOk())
	        .andExpect(content().json("[]"));
	}

	@Test
	@WithMockUser(roles = "employee")
	void getEmployee_shouldReturnEmployee() throws Exception {
	    EmployeeDTO dto = new EmployeeDTO();
	    dto.setEmployeeId(1);
	    when(employeeService.getEmployeeById(1)).thenReturn(dto);

	    mockMvc.perform(get("/employee/api/v1/1"))
	        .andExpect(status().isOk())
	        .andExpect(content().json(objectMapper.writeValueAsString(dto)));
	}

	@Test
	void employee_unAuthorize() throws Exception{
		mockMvc.perform(get("/employee/api/v1/1"))
		.andExpect(status().isUnauthorized());
	}
	
	@Test
	@WithMockUser(roles = "employee")
	void getEmployee_shouldReturnInternalServerError() throws Exception {
	    when(employeeService.getEmployeeById(99)).thenThrow(new RuntimeException("Not found"));

	    mockMvc.perform(get("/employee/api/v1/99"))
	        .andExpect(status().isInternalServerError());
	}

	@Test
	@WithMockUser(roles = "employee")
	void newEmployee_shouldCreateEmployee() throws Exception {
	    EmployeeDTO dto = new EmployeeDTO();
	    dto.setEmployeeId(1);
	    dto.setFirstName("Rahul");      
	    dto.setLastName("R");
	    dto.setMobileNo("6666666666");
	    dto.setGenderIdentity("male");  
	    dto.setBasicSalary(1100);
	    dto.setAge(30);
	    dto.setLocation("Chennai");    
	    dto.setState("Tamil Nadu");       
	    dto.setCountry("India");          
	    dto.setDesignation("Developer");  
	    dto.setHike(2000);
	    dto.setBonus(1500);
	    dto.setIncentive(3000);
	    dto.setGrossSalary(10000);
	    dto.setDepartmentID(1);
	    when(employeeService.createEmployee(any(EmployeeDTO.class))).thenReturn("Created");

	    mockMvc.perform(post("/employee/api/v1")
	            .contentType(MediaType.APPLICATION_JSON)
	            .with(csrf())
	            .content(objectMapper.writeValueAsString(dto)))
	        .andExpect(status().isCreated())
	        .andExpect(content().string("Created"));
	}

	@Test
	@WithMockUser(roles = "employee")
	void newEmployee_shouldReturnBadRequest() throws Exception {
	    EmployeeDTO dto = new EmployeeDTO();
	    dto.setEmployeeId(1);
	    dto.setFirstName("Rahul");      
	    dto.setLastName("R");
	    dto.setMobileNo("6666666666");
	    dto.setGenderIdentity("male");  
	    dto.setBasicSalary(1100);
	    dto.setAge(30);
	    dto.setLocation("Chennai");    
	    dto.setState("Tamil Nadu");       
	    dto.setCountry("India");          
	    dto.setDesignation("Developer");  
	    dto.setHike(2000);
	    dto.setBonus(1500);
	    dto.setIncentive(3000);
	    dto.setGrossSalary(10000);
	    dto.setDepartmentID(1);

	    when(employeeService.createEmployee(any(EmployeeDTO.class)))
	        .thenThrow(new IllegalArgumentException("Invalid"));

	    mockMvc.perform(post("/employee/api/v1")
	            .contentType(MediaType.APPLICATION_JSON)
	    		    .with(csrf())
	            .content(objectMapper.writeValueAsString(dto)))
	        .andExpect(status().isBadRequest());
	}

	@Test
	@WithMockUser(roles = "admin")
	void newEmployee_shouldReturnInternalServerError() throws Exception {
	    EmployeeDTO dto = new EmployeeDTO();
	    when(employeeService.createEmployee(any(EmployeeDTO.class)))
	        .thenThrow(new RuntimeException("DB error"));

	    mockMvc.perform(post("/employee/api/v1")
	            .contentType(MediaType.APPLICATION_JSON)
	            .with(csrf())
	            .content(objectMapper.writeValueAsString(dto)))
	        .andExpect(status().isInternalServerError());
	}
	
	@Test
	@WithMockUser(roles = "admin")
	void updateOrCreateEmployee_shouldUpdate() throws Exception {
	    EmployeeDTO dto = new EmployeeDTO();
	    dto.setEmployeeId(1);
	    dto.setFirstName("Rahul");      
	    dto.setLastName("R");
	    dto.setMobileNo("6666666666");
	    dto.setGenderIdentity("male");  
	    dto.setBasicSalary(1100);
	    dto.setAge(30);
	    dto.setLocation("Chennai");    
	    dto.setState("Tamil Nadu");       
	    dto.setCountry("India");          
	    dto.setDesignation("Developer");  
	    dto.setHike(2000);
	    dto.setBonus(1500);
	    dto.setIncentive(3000);
	    dto.setGrossSalary(10000);
	    dto.setDepartmentID(1);
	    when(employeeService.updateEmployee(any(EmployeeDTO.class), eq(1))).thenReturn("Updated");

	    mockMvc.perform(put("/employee/api/v1/1")
	            .contentType(MediaType.APPLICATION_JSON)
	            .with(csrf())
	            .content(objectMapper.writeValueAsString(dto)))
	        .andExpect(status().isOk())
	        .andExpect(content().string("Updated"));
	}
	
	@Test
	@WithMockUser(roles = "admin")
	void updateOrCreateEmployee_shouldReturnInternalServerError() throws Exception {
	    EmployeeDTO dto = new EmployeeDTO();
	    when(employeeService.updateEmployee(any(EmployeeDTO.class), eq(1)))
	        .thenThrow(new RuntimeException("Error"));

	    mockMvc.perform(put("/employee/api/v1/1")
	            .contentType(MediaType.APPLICATION_JSON)
	            .with(csrf())
	            .content(objectMapper.writeValueAsString(dto)))
	        .andExpect(status().isInternalServerError());
	}
	
	@Test
	@WithMockUser(roles = "admin")
	void deleteEmployee_shouldDelete() throws Exception {
	    when(employeeService.deleteEmployee(1)).thenReturn("Deleted");

	    mockMvc.perform(delete("/employee/api/v1/1")
		    .with(csrf()))
	        .andExpect(status().isOk())
	        .andExpect(content().string("Deleted"));
	}

	@Test
	@WithMockUser(roles = "admin")
	void deleteEmployee_shouldReturnInternalServerError() throws Exception {
	    when(employeeService.deleteEmployee(99)).thenThrow(new RuntimeException("Not found"));

	    mockMvc.perform(delete("/employee/api/v1/99")
	    		.with(csrf()))
	        .andExpect(status().isInternalServerError());
	}
	
	@Test
	void employeeDTO_allArgsConstructor_shouldInitializeFields() {
	    LocalDate dob = LocalDate.of(1990, 1, 1);
	    LocalDate doj = LocalDate.of(2020, 1, 1);

	    EmployeeDTO dto = new EmployeeDTO(
	        1,                          
	        "Rahul",                    
	        "R",                        
	        "6666666666",               
	        "male",                     
	        1100,                       
	        30,                         
	        "Chennai",                  
	        "Some Address",             
	        "Tamil Nadu",               
	        "India",                     
	        "Developer",                
	        dob,                        
	        doj,                        
	        "rahul@example.com",        
	        2000,                       
	        1500,                       
	        3000,                       
	        10000,                      
	        1,                          
	        "IT",                       
	        "Manager",                  
	        "it@example.com",           
	        "9999999999"               
	    );

	    assertEquals(1, dto.getEmployeeId());
	    assertEquals("Rahul", dto.getFirstName());
	    assertEquals("IT", dto.getDepartmentName());
	    assertEquals("9999999999", dto.getDeptContactNum());
	}
	
	@Test
	void employee_allArgsConstructor_shouldInitializeFields() {
	    LocalDate dob = LocalDate.of(1990, 1, 1);
	    LocalDate doj = LocalDate.of(2020, 1, 1);

	    Employee emp = new Employee(
	        1,                          
	        "Rahul",                    
	        "R",                        
	        "6666666666",               
	        "male",                     
	        1100,                       
	        30,                         
	        "Chennai",                  
	        "Some Address",             
	        "Tamil Nadu",               
	        "India",                     
	        "Developer",                
	        dob,                        
	        doj,                        
	        "rahul@example.com",        
	        2000,                       
	        1500,                       
	        3000,                       
	        10000,                      
	        1                                      
	    );

	    assertEquals(1, emp.getEmployeeId());
	    assertEquals("Rahul", emp.getFirstName());
	    assertEquals(1, emp.getDepartment_id());

	}
	
	@Test
	void departmentDTO_allArgsConstructor_shouldInitializeFields() {

	    DepartmentDTO deptDTO = new DepartmentDTO(
	                    1,
	                    "IT",
	                    "Justin",
	                    "justin@sample.com",
	                    "6666666666"
	    );

	    assertEquals("Justin", deptDTO.getDepartment_head());
	    assertEquals(1, deptDTO.getDepartment_id());

	}
}
