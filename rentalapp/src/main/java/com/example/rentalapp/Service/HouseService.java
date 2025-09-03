package com.example.rentalapp.Service;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.rentalapp.Entity.House;
import com.example.rentalapp.Repository.HouseRepository;

@Service
public class HouseService {
    @Autowired
    private HouseRepository houseRepository;
    String output;

    public String getAllHouses() {
    	output="";
    	houseRepository.findAll().forEach(h-> {
    		output+="House id: "+h.getId()+"<br>"+"House adress: "+h.getAddress()+"<br>"+"House description: "+h.getDescription()+
    				"<br>"+"House landlord: "+h.getLandlord().getName()+"<br>"
    				+"House tenant: "+h.getTenant().getName().toString()+"<br>"+"<br>";
    		
    	});
    	return output;
        
    }

    public House saveHouse(House house) {
        return houseRepository.save(house);
    }
}
