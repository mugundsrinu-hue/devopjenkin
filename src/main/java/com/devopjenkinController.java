package com;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping(value="/new")
public class devopjenkinController {
@GetMapping(value="/pro")
	public String get() {
		return "Onesoft Mugundhan";
	}
	}

