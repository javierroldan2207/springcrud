package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "persona")
public class Person {
	@Id
	private Integer id;
	@Column(name = "nombre")
	private String name;
	@Column(name = "apellido")
	private String surname;
	@Column(name = "edad")
	private int age;


	public Person(String name, String surname, int age, int id) {
		super();
		this.name = name;
		this.surname = surname;
		this.age = age;
		this.id = id;
	}
	
	public Person() {
		super();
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
	public String getSurname() {
		return surname;
	}
	public void setSurname(String surname) {
		this.surname = surname;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
}
