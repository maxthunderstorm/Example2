package com.example2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Example2Application {

	public static void main(String[] args) {
		SpringApplication.run(Example1Application.class, args);

        Random random = new Random();
        int secretNumber = random.nextInt(10) + 1;
        System.out.println("Generated secret number: " + secretNumber);

        IntStream.rangeClosed(1, 5)
                .map(i -> random.nextInt(10) + 1)
                .forEach(num -> System.out.println("Random guess: " + num));

        System.out.println("Game Over!");
    }
	}

}
