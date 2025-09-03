package com.jspiders.one_to_one.dao;

import java.util.jar.Attributes.Name;

import com.jspiders.one_to_one.dto.AadharCard;
import com.jspiders.one_to_one.dto.Citizen;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class CitizenDao {
	public static void insertCitizen(int citizenId, String name, String gender, String dob, int age) {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();
		EntityTransaction transaction = manager.getTransaction();

		Citizen citizen = new Citizen();
		citizen.setCitizenId(citizenId);
		citizen.setName(name);
		citizen.setGender(gender);
		citizen.setDob(dob);
		citizen.setAge(age);

		transaction.begin();
		manager.persist(citizen);
		transaction.commit();
		System.out.println("Citizen Record created successfully");

	}

	public static void findCitizen(int citizenId) {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();

		Citizen citizen = manager.find(Citizen.class, citizenId);
		if (citizen != null) {
			System.out.println(citizen.getCitizenId());
			System.out.println(citizen.getName());
			System.out.println(citizen.getGender());
			System.out.println(citizen.getDob());
			System.out.println(citizen.getAge());
			System.out.println(citizen.getCard());

		} else {
			System.out.println("invalid id");
		}
	}

	public static void updateAadhar(int citizenId) {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();
		EntityTransaction transaction = manager.getTransaction();

		Citizen citizen = manager.find(Citizen.class, citizenId);
		AadharCard card = citizen.getCard();

		if (card != null) {
			transaction.begin();
         //	manager.persist(citizen);
			card.setAddress("velachery");
			transaction.commit();
		} else {
			System.out.println("aadhar dont have");
		}
	}

	public static void deleteAadhar(int citizenId) {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();
		EntityTransaction transaction = manager.getTransaction();

		Citizen citizen = manager.find(Citizen.class, citizenId);
		AadharCard card = citizen.getCard();

		transaction.begin();
		manager.remove(citizen);
		manager.remove(card);
		transaction.commit();

	}
}
