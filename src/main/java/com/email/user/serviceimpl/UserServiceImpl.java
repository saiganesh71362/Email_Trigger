package com.email.user.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.email.user.configuration.EmailService;
import com.email.user.dto.UserDto;
import com.email.user.entity.User;
import com.email.user.exception.UserNotFoundException;
import com.email.user.repository.UserRepo;
import com.email.user.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private EmailService emailService;

	@Autowired
	private UserRepo userRepo;

	@Override
	public String newUserCreate(UserDto dto) {

		// Check if email already exists
		if (userRepo.existsByEmail(dto.getEmail())) {
			return "Email already registered: " + dto.getEmail();
		}

		// Save new user
		User user = new User();
		user.setName(dto.getName());
		user.setEmail(dto.getEmail());
		user.setContact(dto.getContact());
		user.setAddress(dto.getAddress());
		user.setPassword(dto.getPassword());

		userRepo.save(user);

		// Send email
		emailService.sendRegistrationEmail(user.getEmail(), user.getName());

		return "User registered and email sent to: " + user.getEmail();
	}

	@Override
	public String updateUserById(Long id, UserDto dto) {
		Optional<User> existing = userRepo.findById(id);
		if (existing.isEmpty()) {
			throw new UserNotFoundException("User not found with ID: " + id);

		}

		User user = existing.get();

		// If updating email, check duplication
//        if (!user.getEmail().equals(dto.getEmail()) &&
//                userRepo.existsByEmail(dto.getEmail())) {
//            return "Email already exists: " + dto.getEmail();
//        }

		user.setName(dto.getName());
		user.setEmail(dto.getEmail());
		user.setContact(dto.getContact());
		user.setAddress(dto.getAddress());
		user.setPassword(dto.getPassword());

		userRepo.save(user);

		return "User updated successfully!";
	}

	@Override
	public List<User> getAllUser() {

		List<User> all = userRepo.findAll();
		return all;
	}

	@Override
	public String deleteUserById(Long id) {

		if (!userRepo.existsById(id)) {

			throw new UserNotFoundException("User not found with ID: " + id);

		} else if (userRepo.existsById(id)) {
			userRepo.deleteById(id);
		}

		return "Delete User Success fully Id :" + id;
	}

}
