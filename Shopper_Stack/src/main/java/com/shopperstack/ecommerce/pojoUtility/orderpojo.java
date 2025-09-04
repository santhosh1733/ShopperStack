package com.shopperstack.ecommerce.pojoUtility;

public class orderpojo {
	private String addressId;
	private String buildingInfo;
	private String city;
	private String country;
	private String landmark;
	private String name;
	private String phone;
	private String pincode;
	private String state;
	private String streetInfo;
	private String type;
	private String paymentMode;
	public orderpojo() {
		super();
		// TODO Auto-generated constructor stub
	}
	public orderpojo(String addressId, String buildingInfo, String city, String country, String landmark, String name,
			String phone, String pincode, String state, String streetInfo, String type, String paymentMode) {
		super();
		this.addressId = addressId;
		this.buildingInfo = buildingInfo;
		this.city = city;
		this.country = country;
		this.landmark = landmark;
		this.name = name;
		this.phone = phone;
		this.pincode = pincode;
		this.state = state;
		this.streetInfo = streetInfo;
		this.type = type;
		this.paymentMode = paymentMode;
	}
	public String getAddressId() {
		return addressId;
	}
	public void setAddressId(String addressId) {
		this.addressId = addressId;
	}
	public String getBuildingInfo() {
		return buildingInfo;
	}
	public void setBuildingInfo(String buildingInfo) {
		this.buildingInfo = buildingInfo;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getLandmark() {
		return landmark;
	}
	public void setLandmark(String landmark) {
		this.landmark = landmark;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getPincode() {
		return pincode;
	}
	public void setPincode(String pincode) {
		this.pincode = pincode;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getStreetInfo() {
		return streetInfo;
	}
	public void setStreetInfo(String streetInfo) {
		this.streetInfo = streetInfo;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getPaymentMode() {
		return paymentMode;
	}
	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}
	
	
}
