package com.fixplus.garageapp.config;

import com.fixplus.garageapp.model.IndianCar;
import com.fixplus.garageapp.repository.IndianCarRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(IndianCarRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.saveAll(List.of(
                    new IndianCar("Maruti Suzuki", "Swift"),
                    new IndianCar("Maruti Suzuki", "Baleno"),
                    new IndianCar("Maruti Suzuki", "Wagon R"),
                    new IndianCar("Maruti Suzuki", "Alto"),
                    new IndianCar("Hyundai", "Creta"),
                    new IndianCar("Hyundai", "Venue"),
                    new IndianCar("Hyundai", "i20"),
                    new IndianCar("Tata", "Nexon"),
                    new IndianCar("Tata", "Punch"),
                    new IndianCar("Tata", "Altroz"),
                    new IndianCar("Mahindra", "XUV700"),
                    new IndianCar("Mahindra", "Thar"),
                    new IndianCar("Mahindra", "Scorpio-N"),
                    new IndianCar("Kia", "Seltos"),
                    new IndianCar("Kia", "Sonet"),
                    new IndianCar("Toyota", "Innova Crysta"),
                    new IndianCar("Toyota", "Fortuner")
                ));
                System.out.println("Indian cars database has been initialized.");
            }
        };
    }
}