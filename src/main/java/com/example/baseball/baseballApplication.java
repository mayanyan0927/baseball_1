package com.example.baseball;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
//@Configurationと@EnableAutoConfigurationと@ComponentScanをまとめたもの
public class baseballApplication {

	public static void main(String[] args) {
		SpringApplication.run(baseballApplication .class, args);
		//デフォルトの引数で実行される
	}

}
