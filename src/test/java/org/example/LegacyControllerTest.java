package org.example;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(LegacyController.class)
class LegacyControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockBean
	private LegacyService legacyService;

	@MockBean
	private LegacyValidationService validationService;

	@Test
	void testReverseEndpoint() throws Exception {
		when(legacyService.reverseString("hello")).thenReturn("olleh");

		mockMvc.perform(get("/reverse").param("input", "hello"))
			.andExpect(status().isOk())
			.andExpect(content().string("olleh"));
	}

	@Test
	void testValidateUserEndpoint() throws Exception {
		when(validationService.validateUser("John", "john@example.com")).thenReturn("Valid");

		mockMvc.perform(get("/validateUser")
			.param("name", "John")
			.param("email", "john@example.com"))
			.andExpect(status().isOk())
			.andExpect(content().string("Valid"));
	}
}