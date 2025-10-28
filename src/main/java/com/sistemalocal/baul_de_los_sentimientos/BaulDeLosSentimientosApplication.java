package com.sistemalocal.baul_de_los_sentimientos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class BaulDeLosSentimientosApplication {

	public static void main(String[] args) {
		SpringApplication.run(BaulDeLosSentimientosApplication.class, args);

		PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
		String passwordEncriptada = passwordEncoder.encode("12345"); // tu contraseña en texto plano
        System.out.println("###########   "+ passwordEncriptada +"   ####################");
	}

}
