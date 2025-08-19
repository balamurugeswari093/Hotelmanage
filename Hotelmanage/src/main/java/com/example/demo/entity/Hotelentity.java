package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Hotelentity {
@Id	

private int hotelid;
private String hotelname;
public int getHotelid() {
	return hotelid;
}
public String getHotelname() {
	return hotelname;
}
public void setHotelname(String hotelname) {
	this.hotelname = hotelname;
}
public void setHotelid(int hotelid) {
	this.hotelid = hotelid;
}
public Hotelentity(int hotelid, String hotelname) {
	super();
	this.hotelid = hotelid;
	this.hotelname = hotelname;
}
public Hotelentity() {
	super();
	// TODO Auto-generated constructor stub
}

}
