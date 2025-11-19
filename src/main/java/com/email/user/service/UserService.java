package com.email.user.service;

import java.util.List;

import com.email.user.dto.UserDto;
import com.email.user.entity.User;

public interface UserService {

	public String newUserCreate(UserDto userDto);

	public String updateUserById(Long id, UserDto userDto);

	List<User> getAllUser();

	String deleteUserById(Long id);
}
