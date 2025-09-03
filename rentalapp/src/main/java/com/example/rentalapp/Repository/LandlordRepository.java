package com.example.rentalapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.rentalapp.Entity.Landlord;

public interface LandlordRepository extends JpaRepository<Landlord, Long>{

}
