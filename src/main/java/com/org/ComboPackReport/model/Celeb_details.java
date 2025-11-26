package com.org.ComboPackReport.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="tb_celeb_report")
public class Celeb_details {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY) private int id;

@Column(name="date")
private String date; 

@Column(name="celeb")
private String celeb;

@Column(name="Paid_act")
private String Paid_act;

@Column(name="low_act")
private String low_act;

@Column(name="act_rev")
private String Act_rev;


@Column(name="ren_cnt")
private String Ren_cnt;

@Column(name="low_ren")
private String low_ren;

@Column(name="ren_rev")
private String Ren_rev;

@Column(name="dct")
private String Dct;

@Column (name="totla_rev")
private String Total_rev;

@Column(name="total_act")
private String Total_act;

@Column(name="active_base")
private String active_base;

public int getId() {
	return id;
}

public void setId(int id) {
	this.id = id;
}

public String getDate() {
	return date;
}

public void setDate(String date) {
	this.date = date;
}

public String getCeleb() {
	return celeb;
}

public void setCeleb(String celeb) {
	this.celeb = celeb;
}

public String getPaid_act() {
	return Paid_act;
}

public void setPaid_act(String paid_act) {
	Paid_act = paid_act;
}

public String getLow_act() {
	return low_act;
}

public void setLow_act(String low_act) {
	this.low_act = low_act;
}

public String getAct_rev() {
	return Act_rev;
}

public void setAct_rev(String act_rev) {
	Act_rev = act_rev;
}

public String getRen_cnt() {
	return Ren_cnt;
}

public void setRen_cnt(String ren_cnt) {
	Ren_cnt = ren_cnt;
}

public String getlow_ren() {
	return low_ren;
}

public void setlow_ren(String low_ren) {
	low_ren = low_ren;
}

public String getRen_rev() {
	return Ren_rev;
}

public void setRen_rev(String ren_rev) {
	Ren_rev = ren_rev;
}

public String getDct() {
	return Dct;
}

public void setDct(String dct) {
	Dct = dct;
}

public String getTotal_rev() {
	return Total_rev;
}

public void setTotal_rev(String total_rev) {
	Total_rev = total_rev;
}

public String getTotal_act() {
	return Total_act;
}

public void setTotal_act(String total_act) {
	Total_act = total_act;
}


public String getActive_base() {
	return active_base;
}

public void setActive_base(String active_base) {
	this.active_base = active_base;
}

@Override
public String toString() {
	return "Celeb_details [id=" + id + ", Date=" + date + ", celeb=" + celeb + ", Paid_act=" + Paid_act + ", low_act="
			+ low_act + ", Act_rev=" + Act_rev + ", Ren_cnt=" + Ren_cnt + ",low_ren=" + low_ren + ", Ren_rev=" + Ren_rev + ", Dct=" + Dct
			+ ", Total_rev=" + Total_rev + ", Total_act=" + Total_act + "]";
}






}
