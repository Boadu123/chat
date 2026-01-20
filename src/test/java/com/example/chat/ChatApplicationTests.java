package com.example.chat;

import com.example.chat.config.DotenvInitializer;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfiguration;

@SpringBootTest
@ContextConfiguration(initializers = DotenvInitializer.class)
class ChatApplicationTests {

	@Test
	void contextLoads() {
	}

}
