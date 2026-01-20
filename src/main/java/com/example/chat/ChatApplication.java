package com.example.chat;

import com.example.chat.config.DotenvInitializer;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ChatApplication {

	public static void main(String[] args) {
		new SpringApplicationBuilder(ChatApplication.class)
				.initializers(new DotenvInitializer())
				.run(args);
	}
}