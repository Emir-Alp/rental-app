package com.example.rentalapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.rentalapp.Entity.Tenant;

public interface TenantRepository extends JpaRepository<Tenant, Long> {

}
