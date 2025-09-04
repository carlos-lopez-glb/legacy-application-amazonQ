package org.example;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class LegacyValidationServiceTest {

	@Autowired
	private LegacyValidationService validationService;

	@Test
	void testValidUser() {
		String result = validationService.validateUser("John Doe", "john@example.com");
		assertEquals("Valid", result);
	}

	@Test
	void testInvalidEmail() {
		String result = validationService.validateUser("John Doe", "invalid-email");
		assertTrue(result.contains("email"));
	}

	@Test
	void testEmptyName() {
		String result = validationService.validateUser("", "john@example.com");
		assertTrue(result.contains("name"));
	}

	@Test
	void testMultipleValidationErrors() {
		String result = validationService.validateUser("", "invalid-email");
		assertTrue(result.contains("name") && result.contains("email"));
	}
}