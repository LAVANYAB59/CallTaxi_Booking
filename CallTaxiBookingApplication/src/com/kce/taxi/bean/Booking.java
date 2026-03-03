package com.kce.taxi.bean;

public class Booking {
private static int idCounter=1;
private int bookingId;
private int customerId;
private char from;
private char to;
private int pickTime;
private int dropTime;
private int amount;
public Booking(int cutomerId,char from,char to,int pickTime,int dropTime,int amount) {
	this.bookingId=idCounter++;
	this.customerId=customerId;
	this.from=from;
	this.to=to;
	this.pickTime=pickTime;
	this.dropTime=dropTime;
	this.amount=amount;
}
public int getBookingId() {
	return bookingId;
}
public int getCustomerId() {
	return customerId;
}
public char getFrom() {
	return from;
}
public char getTo() {
	return to;
}
public int getPickTime() {
	return pickTime;
}
public int getDropTime() {
	return dropTime;
}
public int getAmount() {
	return amount;
}
}
