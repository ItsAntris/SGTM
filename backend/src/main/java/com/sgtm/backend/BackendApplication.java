package com.sgtm.backend;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.sgtm.backend.model.Client;
import com.sgtm.backend.repository.ClientRepository;

@SpringBootApplication
public class BackendApplication {
	public static void main(String[] args) {
		SpringApplication.run(BackendApplication.class, args);
	}
		@Bean
		CommandLineRunner commandLineRunner(ClientRepository clientRepository){
			return args -> {
				Client client = new Client(
					"John",
					"Doe",
					"123456789",
					123456789,
					"Main Street",
					123,
					"1A",
					12345,
					"Anytown",
					"No observations"
				);
				clientRepository.save(client);
				Client client2 = clientRepository.findById(1L).get();
				System.out.println(client2.toString());
			};
		}
}
