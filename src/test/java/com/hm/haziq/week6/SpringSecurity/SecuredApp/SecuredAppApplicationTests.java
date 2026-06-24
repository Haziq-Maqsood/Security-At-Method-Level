package com.hm.haziq.week6.SpringSecurity.SecuredApp;

import com.hm.haziq.week6.SpringSecurity.SecuredApp.Entities.UserEntity;
import com.hm.haziq.week6.SpringSecurity.SecuredApp.Services.JWTService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SecuredAppApplicationTests {

	@Autowired
	private JWTService jwtService;

	@Test
	void createJWTToken() {
		UserEntity user = new UserEntity(4L,"haziq@gmail.com","1234","haziq");

		String token = jwtService.generateToken(user);
		System.out.println(token);
		System.out.println(jwtService.getUserIdFromToken(token));
	}
}
