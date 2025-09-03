package com.example.rentalapp.Controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.rentalapp.Entity.House;
import com.example.rentalapp.Service.HouseService;

@RestController
@RequestMapping("/houses")
public class HouseController {
    @Autowired
    private HouseService houseService;

    @GetMapping
    public String getAllHouses() {
        return houseService.getAllHouses();
    }

    @PostMapping
    public House createHouse(@RequestBody House house) {
        return houseService.saveHouse(house);
    }
}
