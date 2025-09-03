package com.example.rentalapp.Controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.rentalapp.Entity.Landlord;
import com.example.rentalapp.Service.LandlordService;

@RestController
@RequestMapping("/landlords")
public class LandlordController {
    @Autowired
    private LandlordService landlordService;

    @GetMapping
    public  String getAllLandlords() {     
    return landlordService.getAllLandlords();   
   
    }

    @PostMapping
    public Landlord createLandlord(@RequestBody Landlord landlord) {
        return landlordService.saveLandlord(landlord);
    }
}
