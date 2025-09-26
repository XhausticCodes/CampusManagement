package edu.infosys.lostAndFoundApplication.bean;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Description {
	@Id
	private Long itemId;
	private String itemName;
	private String category;
	private String color;
	private String brand;
	private String location;
		
	public Description() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Description(Long itemId, String itemName, String category, String color, String brand, String location) {
		super();
		this.itemId = itemId;
		this.itemName = itemName;
		this.category = category;
		this.color = color;
		this.brand = brand;
		this.location = location;
	}
	public Long getItemId() {
		return itemId;
	}
	public void setItemId(Long itemId) {
		this.itemId = itemId;
	}
	public String getItemName() {
		return itemName;
	}
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
}
