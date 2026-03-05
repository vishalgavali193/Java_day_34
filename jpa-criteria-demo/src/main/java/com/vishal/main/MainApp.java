package com.vishal.main;

import com.vishal.dao.ItemDAO;

public class MainApp {

public static void main(String[] args) {

ItemDAO dao = new ItemDAO();

dao.insertItems();

dao.getAllItems();

dao.priceGreaterThan();

dao.likeQuery();

dao.betweenQuery();

dao.countItems();

dao.updatePrice();

dao.deleteItem();

}
}