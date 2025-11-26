package com.org.ComboPackReport.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table (name= "tb_celebcode_combo")
public class Celebcode {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY) private int id;

 
 @Column(name="celeb")
 private String celeb;
 
public int getId() {
	return id;
}

public void setId(int id) {
	this.id = id;
}

public String getCeleb() {
	return celeb;
}

public void setCeleb(String celeb) {
	this.celeb = celeb;
}
 
}
