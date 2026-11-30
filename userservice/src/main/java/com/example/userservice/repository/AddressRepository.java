package com.example.userservice.repository;

import com.example.userservice.entity.UserAddress;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<UserAddress, Long> {


}
