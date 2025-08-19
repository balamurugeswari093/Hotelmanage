package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Hotelentity;

@Repository
public interface Hotelrepo extends JpaRepository <Hotelentity,Integer> {
	

}
 