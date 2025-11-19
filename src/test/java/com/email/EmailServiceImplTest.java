package com.email;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import com.email.user.entity.User;
import com.email.user.repository.UserRepo;
import com.email.user.service.UserService;
import com.email.user.serviceimpl.UserServiceImpl;

@SpringBootTest
public class EmailServiceImplTest {

	@Mock
	UserRepo userRepo;

	@InjectMocks
	UserServiceImpl userServiceImpl;

	@Test
	@Order(3)
	void getAllUser() {

		List<User> userList = new ArrayList<User>();

		User user1 = new User(1L, "Saignesh", "saiganesh71362@gmail.com", "Sai71362@", "8186058001", "Venkatagiri");

		User user2 = new User(1L, "Ganesh", "saiganesh@gmail.com", "Sai71362#", "8186058001", "Venkatagiri");
		userList.add(user1);
		userList.add(user2);

		when(userRepo.findAll()).thenReturn(userList);
		assertEquals(2, userServiceImpl.getAllUser().size());
	}

}
