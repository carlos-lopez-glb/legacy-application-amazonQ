package org.example;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class LegacyServiceTest {

	@Autowired
	private LegacyService legacyService;

	@Test
	void testReverseString() {
		assertEquals("olleh", legacyService.reverseString("hello"));
		assertEquals("", legacyService.reverseString(""));
		assertEquals("a", legacyService.reverseString("a"));
	}

	@Test
	void testReverseStringNull() {
		assertNull(legacyService.reverseString(null));
	}
}