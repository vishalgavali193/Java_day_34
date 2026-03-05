package com.vishal.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Item {

@Id
private int id;

private String itemName;

private int itemPrice;

private String itemDescription;

public Item() {}

public Item(int id,String itemName,int itemPrice,String itemDescription){
this.id=id;
this.itemName=itemName;
this.itemPrice=itemPrice;
this.itemDescription=itemDescription;
}

@Override
public String toString() {
	return "Item [id=" + id + ", itemName=" + itemName + ", itemPrice=" + itemPrice + ", itemDescription="
			+ itemDescription + "]";
}

}