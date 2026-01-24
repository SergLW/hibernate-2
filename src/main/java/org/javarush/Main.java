package org.javarush;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.javarush.dao.InitEntityDAO;
import org.javarush.entity.Customer;
import org.javarush.repository.RepositoryFactoryDB;
import org.javarush.service.EntityService;

public class Main {

    public static void main(String[] args) {
        SessionFactory sessionFactory = RepositoryFactoryDB.getSessionFactory();
        InitEntityDAO initEntityDAO = new InitEntityDAO(sessionFactory);
        EntityService entityService = new EntityService(initEntityDAO, sessionFactory);

//        Customer customer = entityService.createCustomer();
//        System.out.println("Customer created with id=" + customer.getId());

//        entityService.returnFilmToStore();
//        System.out.println("Customer returned Film");

//        entityService.customerRentInventory(customer);
//        System.out.println("Customer rent inventory updated with id=" + customer.getId());

        entityService.newFilmWasMade();
        System.out.println("New film added");

    }
}
