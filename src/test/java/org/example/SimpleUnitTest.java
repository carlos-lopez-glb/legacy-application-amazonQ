package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SimpleUnitTest {

	@Test
	void testLegacyServiceDirectly() {
		LegacyService service = new LegacyService();
		assertEquals("olleh", service.reverseString("hello"));
		assertEquals("", service.reverseString(""));
		assertNull(service.reverseString(null));
	}

	@Test
	void testValidationServiceDirectly() {
		LegacyValidationService service = new LegacyValidationService();
		assertEquals("Valid", service.validateUser("John Doe", "john@example.com"));
		assertTrue(service.validateUser("", "john@example.com").contains("must not be empty"));
		assertTrue(service.validateUser("John", "invalid-email").contains("must be a well-formed email address"));
	}
}