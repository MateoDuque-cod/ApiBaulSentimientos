package com.sistemalocal.baul_de_los_sentimientos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
@ComponentScan(excludeFilters = @ComponentScan.Filter(
    type = FilterType.REGEX, 
    pattern = "com\\.sistemalocal\\.baul_de_los_sentimientos\\.compras\\..*"
))
public class BaulDeLosSentimientosApplication {

	public static void main(String[] args) {
		SpringApplication.run(BaulDeLosSentimientosApplication.class, args);



		String contrasenaEncriptada = new BCryptPasswordEncoder().encode("12345");
		System.out.println(contrasenaEncriptada);
	}

}
