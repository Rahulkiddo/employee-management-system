package com.own.project.department_service.Controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.own.project.department_service.Exception.DepartmentNotFoundException;
import com.own.project.department_service.Model.Department;
import com.own.project.department_service.Service.DepartmentService;

@WebMvcTest(DepartmentController.class)
@AutoConfigureMockMvc
class DepartmentControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private DepartmentService departmentService;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	void testGetAllDepartment() throws Exception {

		Department dept = new Department();
		dept.setDepartment_id(1);
		dept.setDepartment_name("IT");
		dept.setDepartment_head("Justin");

		when(departmentService.getAllDepartments()).thenReturn(Arrays.asList(dept));

		mockMvc.perform(get("/department/api/v1").contentType(MediaType.APPLICATION_JSON)).andExpect(status().isOk())
				.andExpect(content().json(objectMapper.writeValueAsString(Arrays.asList(dept))));
	}

	@Test
	void getAllDepartments_shouldReturnEmptyList() throws Exception {
		when(departmentService.getAllDepartments()).thenReturn(List.of());
		mockMvc.perform(get("/department/api/v1")).andExpect(status().isOk()).andExpect(content().json("[]"));
	}

	@Test
	void getAllDepartments_shouldReturnInternalServerError() throws Exception {
		when(departmentService.getAllDepartments()).thenThrow(new RuntimeException("DB error"));
		mockMvc.perform(get("/department/api/v1")).andExpect(status().isInternalServerError());
	}

	@Test
	void getDepartmentById_shouldReturnDepartment() throws Exception {
		Department dept = new Department();
		dept.setDepartment_id(1);
		dept.setDepartment_name("IT");
		dept.setDepartment_head("Justin");

		when(departmentService.getDepartmentById(1)).thenReturn(dept);
		mockMvc.perform(get("/department/api/v1/1")).andExpect(status().isOk())
				.andExpect(content().json(objectMapper.writeValueAsString(dept)));
	}

	@Test
	void getDepartmentById_shouldReturnNotFound() throws Exception {
		when(departmentService.getDepartmentById(99)).thenThrow(new DepartmentNotFoundException("Not found"));
		mockMvc.perform(get("/department/api/v1/99")).andExpect(status().isNotFound());
	}

	@Test
	void getDepartmentById_shouldReturnInternalServerError() throws Exception {
		when(departmentService.getDepartmentById(1)).thenThrow(new RuntimeException("DB error"));
		mockMvc.perform(get("/department/api/v1/1")).andExpect(status().isInternalServerError());
	}

	@Test
	void newDepartment_shouldCreateDepartment() throws Exception {
		Department dept = new Department();
		dept.setDepartment_id(1);
		dept.setDepartment_name("IT");
		dept.setDepartment_head("Justin");

		when(departmentService.newDepartment(any(Department.class))).thenReturn("Created");
		mockMvc.perform(post("/department/api/v1").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(dept))).andExpect(status().isCreated())
				.andExpect(content().string("Created"));
	}

	@Test
	void newDepartment_shouldReturnBadRequest() throws Exception {
		Department dept = new Department();
		when(departmentService.newDepartment(any(Department.class))).thenThrow(new IllegalArgumentException("Invalid"));
		mockMvc.perform(post("/department/api/v1").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(dept))).andExpect(status().isBadRequest());
	}

	@Test
	void newDepartment_shouldReturnInternalServerError() throws Exception {
		Department dept = new Department();
		when(departmentService.newDepartment(any(Department.class))).thenThrow(new RuntimeException("DB error"));
		mockMvc.perform(post("/department/api/v1").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(dept))).andExpect(status().isInternalServerError());
	}

	@Test
	void updateDepartment_shouldUpdateDepartment() throws Exception {
		Department dept = new Department();
		dept.setDepartment_id(1);
		dept.setDepartment_name("IT");
		dept.setDepartment_head("Justin");

		when(departmentService.updateDepartment(any(Department.class), eq(1))).thenReturn("Updated");
		mockMvc.perform(put("/department/api/v1/1").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(dept))).andExpect(status().isOk())
				.andExpect(content().string("Updated"));
	}

	@Test
	void updateDepartment_shouldReturnInternalServerError() throws Exception {
		Department dept = new Department();
		when(departmentService.updateDepartment(any(Department.class), eq(1)))
				.thenThrow(new RuntimeException("DB error"));
		mockMvc.perform(put("/department/api/v1/1").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(dept))).andExpect(status().isInternalServerError());
	}

	@Test
	void deleteDepartmentById_shouldDeleteDepartment() throws Exception {
		when(departmentService.deleteDepartmentById(1)).thenReturn("Deleted");
		mockMvc.perform(delete("/department/api/v1/1")).andExpect(status().isOk())
				.andExpect(content().string("Deleted"));
	}

	@Test
	void deleteDepartmentById_shouldReturnInternalServerError() throws Exception {
		when(departmentService.deleteDepartmentById(1)).thenThrow(new RuntimeException("Not found"));
		mockMvc.perform(delete("/department/api/v1/1")).andExpect(status().isInternalServerError());
	}

	@Test
	void department_allArgsConstructor_shouldInitializeFields() {

		Department department = new Department(1, "IT", "Justin", "justin@sample.com", "6666666666");

		assertEquals("Justin", department.getDepartment_head());
		assertEquals(1, department.getDepartment_id());

	}
}
