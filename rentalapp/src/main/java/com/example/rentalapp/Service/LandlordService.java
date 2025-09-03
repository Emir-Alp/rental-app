package com.example.rentalapp.Service;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.rentalapp.Entity.Landlord;
import com.example.rentalapp.Repository.LandlordRepository;

@Service
public class LandlordService {
    @Autowired
    private LandlordRepository landlordRepository;
    String output;

    public  String getAllLandlords() {
    	output="";
    	landlordRepository.findAll().forEach(l->{
    		output+="Landlord id: "+l.getId()+"<br>"+"Landlord name: "+l.getName()+"<br>"+"Landlord E-Mail: "+l.getEmail()+"<br>";
    		
    		output += "Houses owned by this landlord: <br>";
    		
    		if(l.getHouses()!=null && !l.getHouses().isEmpty()) {
    			l.getHouses().forEach(h->{
    				output += "House id: " + h.getId() + "<br>" 
    	                      + "House address: " + h.getAddress() + "<br>" 
    	                      + "House price: " + h.getDescription() + "<br>";
    			});
    		}
    		else {
    			output += "No houses owned by this landlord.<br>";
    		}
    		output+="<br>";
    	});
    	
    	
    	
    	return output;
       
    }

    public Landlord saveLandlord(Landlord landlord) {
        return landlordRepository.save(landlord);
    }
}