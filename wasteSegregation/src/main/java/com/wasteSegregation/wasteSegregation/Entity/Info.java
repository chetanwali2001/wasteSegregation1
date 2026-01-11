package com.wasteSegregation.wasteSegregation.Entity;

import jakarta.persistence.Entity;


import jakarta.persistence.Entity;




public class Info {

//	@Entity
    private String wet;
    private String dry;
    private String metal;

    private String id;

	public String getWet() {
		return wet;
	}
	public void setWet(String wet) {
		this.wet = wet;
	}
	public String getDry() {
		return dry;
	}
	public void setDry(String dry) {
		this.dry = dry;
	}
	public String getMetal() {
		return metal;
	}
	public void setMetal(String metal) {
		this.metal = metal;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	@Override
	public String toString() {
		return "Info [wet=" + wet + ", dry=" + dry + ", metal=" + metal + ", id=" + id + ", getWet()=" + getWet()
				+ ", getDry()=" + getDry() + ", getMetal()=" + getMetal() + ", getId()=" + getId() + ", getClass()="
				+ getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}
	
	
  
	
}

