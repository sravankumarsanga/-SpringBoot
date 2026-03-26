package com.example.entity1;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Address {

	@Value("${address.pincode}")
	private int pincode;
	@Value("${address.area}")
	private String area;

	public Address() {
		super();
	}

	public Address(int pincode, String area) {
		super();
		this.pincode = pincode;
		this.area = area;
	}

	public int getPincode() {
		return pincode;
	}

	public void setPincode(int pincode) {
		this.pincode = pincode;
	}

	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}

	@Override
	public String toString() {
		return "Address [pincode=" + pincode + ", area=" + area + "]";
	}
}
