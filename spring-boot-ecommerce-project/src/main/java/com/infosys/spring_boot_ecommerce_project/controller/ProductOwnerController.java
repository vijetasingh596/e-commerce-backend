package com.infosys.spring_boot_ecommerce_project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.infosys.spring_boot_ecommerce_project.dao.ProductOwnerDao;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping(value = "owner")
public class ProductOwnerController {
	
	@Autowired
	private ProductOwnerDao ownerDao; 

	@Autowired
	private HttpSession httpSession;
	
	
	
}
