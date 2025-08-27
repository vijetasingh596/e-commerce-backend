package com.infosys.spring_boot_ecommerce_project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.infosys.spring_boot_ecommerce_project.dao.UserDao;
import com.infosys.spring_boot_ecommerce_project.entity.User;
import com.infosys.spring_boot_ecommerce_project.password.PasswordUtil;

@RestController
@RequestMapping(value = "/user")
public class UserController {

	@Autowired
	private UserDao userDao;
	
	@PostMapping(value = "/saveUser")
	public ResponseEntity<?> saveUserController(@RequestBody User user) {
		
		String encodedPass=PasswordUtil.encodePassword(user.getPassword());
		
		user.setPassword(encodedPass);
		
		User user2=userDao.saveUserDao(user);
		
		return ResponseEntity.ok(user2);
	}

//	@Override
//	public User getUserByIdDao(int userId) {
//		
//		return userRepository.findById(userId)
//				.orElseThrow(()->new RuntimeException("given user id not present "+userId));
//	}
//
//	@Override
//	public User getUserByEmailDao(String userEmail) {
//		
//		return userRepository.findByEmail(userEmail)
//				.orElseThrow(()->new RuntimeException("given user email not present "+userEmail));
//	}
//
//	@Override
//	public List<User> getAllUserDao() {
//		
//		return userRepository.findAll();
//	}

}
