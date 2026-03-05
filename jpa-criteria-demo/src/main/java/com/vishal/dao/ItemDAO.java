package com.vishal.dao;

import jakarta.persistence.*;
import jakarta.persistence.criteria.*;

import com.vishal.entity.Item;

import java.util.List;

public class ItemDAO {

EntityManagerFactory emf =
Persistence.createEntityManagerFactory("criteria-unit");

EntityManager em = emf.createEntityManager();


// INSERT DATA
public void insertItems(){

em.getTransaction().begin();

Item i1 = new Item(1,"Chair",1500,"Wooden chair");
Item i2 = new Item(2,"Table",2000,"Dining table");
Item i3 = new Item(3,"Glue",100,"Adhesive glue");

em.persist(i1);
em.persist(i2);
em.persist(i3);

em.getTransaction().commit();

System.out.println("Items inserted");

}


// SELECT ALL ITEMS
public void getAllItems(){

CriteriaBuilder cb = em.getCriteriaBuilder();

CriteriaQuery<Item> cq = cb.createQuery(Item.class);

Root<Item> root = cq.from(Item.class);

cq.select(root);

List<Item> items = em.createQuery(cq).getResultList();

items.forEach(System.out::println);

}


// PRICE > 1000
public void priceGreaterThan(){

CriteriaBuilder cb = em.getCriteriaBuilder();

CriteriaQuery<Item> cq = cb.createQuery(Item.class);

Root<Item> root = cq.from(Item.class);

cq.select(root)
.where(cb.gt(root.get("itemPrice"),1000));

em.createQuery(cq).getResultList()
.forEach(System.out::println);

}


// LIKE QUERY
public void likeQuery(){

CriteriaBuilder cb = em.getCriteriaBuilder();

CriteriaQuery<Item> cq = cb.createQuery(Item.class);

Root<Item> root = cq.from(Item.class);

cq.select(root)
.where(cb.like(root.get("itemName"),"%Chair%"));

em.createQuery(cq).getResultList()
.forEach(System.out::println);

}


// BETWEEN QUERY
public void betweenQuery(){

CriteriaBuilder cb = em.getCriteriaBuilder();

CriteriaQuery<Item> cq = cb.createQuery(Item.class);

Root<Item> root = cq.from(Item.class);

cq.select(root)
.where(cb.between(root.get("itemPrice"),100,2000));

em.createQuery(cq).getResultList()
.forEach(System.out::println);

}


// COUNT ITEMS
public void countItems(){

CriteriaBuilder cb = em.getCriteriaBuilder();

CriteriaQuery<Long> cq = cb.createQuery(Long.class);

Root<Item> root = cq.from(Item.class);

cq.select(cb.count(root));

System.out.println(
em.createQuery(cq).getSingleResult()
);

}


// UPDATE PRICE
public void updatePrice(){

CriteriaBuilder cb = em.getCriteriaBuilder();

CriteriaUpdate<Item> update =
cb.createCriteriaUpdate(Item.class);

Root<Item> root = update.from(Item.class);

update.set("itemPrice",500)
.where(cb.equal(root.get("itemName"),"Glue"));

em.getTransaction().begin();
em.createQuery(update).executeUpdate();
em.getTransaction().commit();

System.out.println("Item Updated");

}


// DELETE ITEM
public void deleteItem(){

CriteriaBuilder cb = em.getCriteriaBuilder();

CriteriaDelete<Item> delete =
cb.createCriteriaDelete(Item.class);

Root<Item> root = delete.from(Item.class);

delete.where(cb.lt(root.get("itemPrice"),200));

em.getTransaction().begin();
em.createQuery(delete).executeUpdate();
em.getTransaction().commit();

System.out.println("Item Deleted");

}

}