
package org.jsp.bms.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class MyBook {
   @Id

	private int id;
	private String name;
	private String authorName;
	private int price;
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
	public String getAuthorName() {
		return authorName;
	}
	public void setAuthorName(String authorName) {
		this.authorName = authorName;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	@Override
	public String toString() {
		return "MyBook [id=" + id + ", name=" + name + ", authorName=" + authorName + ", price=" + price + "]";
	}
	public MyBook(int id, String name, String authorName, int price) {
		super();
		this.id = id;
		this.name = name;
		this.authorName = authorName;
		this.price = price;
	}
	public MyBook() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
