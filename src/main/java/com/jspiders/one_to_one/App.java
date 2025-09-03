package com.jspiders.one_to_one;

import com.jspiders.one_to_one.dao.AadharDao;
import com.jspiders.one_to_one.dao.CitizenDao;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;


public class App {
    public static void main(String[] args) {
      
//    	EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
    	
//    	CitizenDao.insertCitizen(1, "yovel", "male", "02/06/2003", 23);
//    	CitizenDao.insertCitizen(2, "akil", "male", "23/07/2003", 23);
//    	CitizenDao.insertCitizen(3, "dinesh", "male", "12/12/2003", 23);
//    	CitizenDao.insertCitizen(4, "logesh", "male", "02/10/2003", 23);
//    	CitizenDao.insertCitizen(5, "mani", "male", "02/02/2003", 23);
    	
//    	CitizenDao.findCitizen(1);
    
//    	CitizenDao.updateAadhar(2);
//    	CitizenDao.deleteAadhar(1);
    	
//    	AadharDao.insetAadhar(1, 1234567, "yovel", "chennai", 600042, 1);
//    	AadharDao.insetAadhar(2, 3412098, "akil", "trichy", 600042, 2);
//    	AadharDao.insetAadhar(3, 3456789, "dinesh", "chennai", 600042, 3);
//    	AadharDao.insetAadhar(4, 9812345, "logesh", "namakkal", 600042, 4);
//    	AadharDao.insetAadhar(5, 1034567, "mani", "salem", 600042, 5);
    	
    	AadharDao.findAadhar(1);
    	
    }
}
