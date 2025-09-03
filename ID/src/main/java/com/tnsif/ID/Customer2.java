package com.tnsif.ID;

import org.springframework.stereotype.Component;

@Component
public class Customer2 {
	private int id;
	private String cname;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	public void show()
	{
		System.out.println("Customer2 obj printed");
	}
}



