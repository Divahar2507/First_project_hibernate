package com.practice.FirstProjectHibernate;

import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;



@Entity
@Table
public class Students {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	
	@Column
	String name;
	
	@Column
	int mark;
	
	@Column
	String phone;
	
	
	public Students() {
		super();
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", mark=" + mark + ", phone=" + phone + "]";
	}
	public Students(String name, int mark, String phone) {
		super();
		this.name = name;
		this.mark = mark;
		this.phone = phone;
	}
	@Override
	public int hashCode() {
		return Objects.hash(id, mark, name, phone);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Students other = (Students) obj;
		return id == other.id && mark == other.mark && Objects.equals(name, other.name)
				&& Objects.equals(phone, other.phone);
	}
	public Students(int id, String name, int mark, String phone) {
		super();
		this.id = id;
		this.name = name;
		this.mark = mark;
		this.phone = phone;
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
	public int getMark() {
		return mark;
	}
	public void setMark(int mark) {
		this.mark = mark;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	
	

}
