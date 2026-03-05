package com.vishal.main;

import jakarta.persistence.*;

import com.vishal.entity.Student;

public class MainApp {

public static void main(String[] args) {

EntityManagerFactory emf =
Persistence.createEntityManagerFactory("jpa-unit");

EntityManager em = emf.createEntityManager();

em.getTransaction().begin();

Student s = new Student(1,"Vishal",85);

em.persist(s);

em.getTransaction().commit();

em.close();
}
}