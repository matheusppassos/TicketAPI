package br.com.minhaempresa.tickets; // Mudamos o pacote para a pasta raiz!

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication // Só isso! Ela já escaneia TUDO automaticamente agora.
public class TicketApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(TicketApiApplication.class, args);
	}

}