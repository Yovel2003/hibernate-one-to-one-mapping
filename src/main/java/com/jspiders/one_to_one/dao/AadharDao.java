package com.jspiders.one_to_one.dao;

import com.jspiders.one_to_one.dto.AadharCard;
import com.jspiders.one_to_one.dto.Citizen;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class AadharDao {
	public static void insetAadhar(int adharId, long adharNumber, String name, String address, int pincode,
			int citizenId) {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();
		EntityTransaction transaction = manager.getTransaction();

		Citizen citizen = manager.find(Citizen.class, citizenId);
		AadharCard card = new AadharCard();

		card.setAdharId(adharId);
		card.setAdharNumber(adharNumber);
		card.setName(name);
		card.setAddress(address);
		card.setPincode(pincode);
		// setting Aadharcard object into Citizen object
		citizen.setCard(card);

		transaction.begin();
		manager.persist(card);
		transaction.commit();
		System.out.println("adhar Record created successfully");

	}

	public static void findAadhar(int adharId) {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();

		AadharCard card = manager.find(AadharCard.class, adharId);
		Citizen citizen=card.getCitizen();
		System.out.println(citizen.getDob());
		System.out.println(card.getAdharId());
		System.out.println(card.getAdharNumber());
		System.out.println(card.getName());
		System.out.println(card.getAddress());
		System.out.println(card.getPincode());

	}

}
