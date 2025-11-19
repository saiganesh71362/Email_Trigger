package com.email.user.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.email.user.dto.UserDto;
import com.email.user.entity.User;
import com.email.user.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	UserService userService;

	@PostMapping("/newUserCreate")
	public ResponseEntity<String> newUserCreate(@RequestBody UserDto dto) {

		String newUserCreate = userService.newUserCreate(dto);
		return new ResponseEntity<>(newUserCreate, HttpStatus.CREATED);
	}

	@PutMapping("updateUserById/{id}")
	public ResponseEntity<String> updateUserById(@PathVariable Long id, @RequestBody UserDto dto) {
		String updateUserById = userService.updateUserById(id, dto);

		return new ResponseEntity<>(updateUserById, HttpStatus.ACCEPTED);
	}

	@GetMapping("allUser")
	public ResponseEntity<List<User>> getAllUser() {
		List<User> allUser = userService.getAllUser();

		return new ResponseEntity<List<User>>(allUser, HttpStatus.OK);
	}

	@DeleteMapping("deleteUserById/{id}")
	public ResponseEntity<String> deleteUserById(@PathVariable Long id) {
		String deleteUserById = userService.deleteUserById(id);

		return new ResponseEntity<String>(deleteUserById, HttpStatus.OK);
	}

}
