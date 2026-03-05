package com.vishal.dao;

import java.util.List;

import com.vishal.entity.Student;

import jakarta.persistence.*;

public class StudentDAO {

EntityManagerFactory emf =
Persistence.createEntityManagerFactory("jpa-unit");

EntityManager em = emf.createEntityManager();

public void insertStudent(Student s){

em.getTransaction().begin();

em.persist(s);

em.getTransaction().commit();

}

public List<Student> getAllStudents(){

Query q = em.createQuery("SELECT s FROM Student s");

return q.getResultList();
}