package com.fixplus.garageapp.controller;

import com.fixplus.garageapp.model.IndianCar;
import com.fixplus.garageapp.repository.IndianCarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/indiancars")
public class IndianCarController {

    @Autowired
    private IndianCarRepository indianCarRepository;

    @GetMapping
    public List<IndianCar> getAllIndianCars() {
        return indianCarRepository.findAll();
    }
}
