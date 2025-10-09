package com.first.project.own_project.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.first.project.own_project.Service.KafkaProcuderService;


@RestController
@RequestMapping("/kafka")
public class KafkaProcuderController {
	
	private KafkaProcuderService kafkaProcuderService;
	
	public KafkaProcuderController(KafkaProcuderService kafkaProcuderService) {
		this.kafkaProcuderService = kafkaProcuderService;
	}
	
	@PostMapping("/send")
	public void sendMessage(@RequestBody String message) {
		kafkaProcuderService.sendMessgae(message);
	}

}
