package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Hotelentity;
import com.example.demo.repository.Hotelrepo;

@RestController
public class Hotelcontroller {
	
	@Autowired
	public Hotelrepo repo;
	
	@PostMapping("/addhotel")
	public String addhotel(@RequestBody Hotelentity hotel ) {
		
		
		try {
			repo.save(hotel);
			return "hotel created successfully";
		 
	}catch(Exception e) {
		e.printStackTrace();
	}

		return null;
	}


@PutMapping("/updatehotel")
public String updatehotel(@RequestBody Hotelentity hotel ) {
	
	
	try {
		repo.save(hotel);
		return "hotel created successfully";
	 
}catch(Exception e) {
	e.printStackTrace();
}

	return null;
}


@GetMapping("/gethotel")
public List <Hotelentity>gethotel() {
	
	
	try {
		
		return repo.findAll();
	 
 }catch(Exception e) {
	e.printStackTrace();
 }

	return null;
}


@DeleteMapping("/deletehotel/{id}")
public String deletehotel(@PathVariable int id ) {
	
	
	try {
		Hotelentity hot = repo.getOne(id);
		repo.delete(hot);
		return "hotel delete successfully";
	 
}catch(Exception e) {
	e.printStackTrace();
}

	return null;
}
}

