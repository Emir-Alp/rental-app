package com.example.rentalapp.Service;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.rentalapp.Entity.Tenant;
import com.example.rentalapp.Repository.TenantRepository;

@Service
public class TenantService {
    @Autowired
    private TenantRepository tenantRepository;
    String output;

    public String getAllTenants() {
    	output="";
    	tenantRepository.findAll().forEach(t->{
    		output+="Tenant id: "+t.getId()+"<br>"+"Tenant name: "+t.getName()+"<br>"+"Tenant E-Mail: "+t.getEmail()+"<br>"
    				+"Tenant House id: "+t.getHouse().getId()+"<br>"+"Tenant House address: "+t.getHouse().getAddress()
    				+"<br>"+"Tenant House description: "+t.getHouse().getDescription()+"<br>"+"<br>";
    	});
        
    	
    	
    	return output;
    }

    public Tenant saveTenant(Tenant tenant) {
        return tenantRepository.save(tenant);
    }
}