package com.training.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CurrentTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "students")
public class Student
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name;
	private long mobileNo;
	@Column(unique = true,nullable = false)
	private String email;
	@Column(nullable = false)
	private String password;
	private char gender;
	private float percentage;
	private double fee;
	private boolean isMember;
	private LocalDate dob;
	@CurrentTimestamp
	private LocalDateTime joinedAt;
	
	public Student() {
	}

	public Student( String name, long mobileNo, String email, String password, char gender, float percentage,
			double fee, boolean isMember, LocalDate dob, LocalDateTime joinedAt) {
		super();
		this.name = name;
		this.mobileNo = mobileNo;
		this.email = email;
		this.password = password;
		this.gender = gender;
		this.percentage = percentage;
		this.fee = fee;
		this.isMember = isMember;
		this.dob = dob;
		this.joinedAt = joinedAt;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public long getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(long mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public char getGender() {
		return gender;
	}

	public void setGender(char gender) {
		this.gender = gender;
	}

	public float getPercentage() {
		return percentage;
	}

	public void setPercentage(float percentage) {
		this.percentage = percentage;
	}

	public double getFee() {
		return fee;
	}

	public void setFee(double fee) {
		this.fee = fee;
	}

	public boolean getIsMember() {
		return isMember;
	}

	public void setIsMember(boolean isMember) {
		this.isMember = isMember;
	}

	public LocalDate getDob() {
		return dob;
	}

	public void setDob(LocalDate dob) {
		this.dob = dob;
	}

	public LocalDateTime getJoinedAt() {
		return joinedAt;
	}

	public void setJoinedAt(LocalDateTime joinedAt) {
		this.joinedAt = joinedAt;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", mobileNo=" + mobileNo + ", email=" + email + ", password="
				+ password + ", gender=" + gender + ", percentage=" + percentage + ", fee=" + fee + ", isMember="
				+ isMember + ", dob=" + dob + ", joinedAt=" + joinedAt + "]";
	}
}