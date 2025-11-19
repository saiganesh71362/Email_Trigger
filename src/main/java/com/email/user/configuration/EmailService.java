package com.email.user.configuration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

	@Autowired
	private JavaMailSender mailSender;

	public void sendRegistrationEmail(String toEmail, String name) {

		String subject = "Account Registration Successful";

		String message = "Hello " + name + ",\n\n" + "Your account is registered with the email: " + toEmail + "\n\n"
				+ "Thank you!";

		SimpleMailMessage mail = new SimpleMailMessage();
		mail.setTo(toEmail);
		mail.setSubject(subject);
		mail.setText(message);

		mailSender.send(mail);
	}

}
