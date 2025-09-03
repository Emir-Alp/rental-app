package com.example.rentalapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.rentalapp.Entity.House;

public interface HouseRepository extends JpaRepository<House, Long>{

}
