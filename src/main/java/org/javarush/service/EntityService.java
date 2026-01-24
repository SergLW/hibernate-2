package org.javarush.service;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.javarush.dao.InitEntityDAO;
import org.javarush.dao.entity_dao.ActorDAO;
import org.javarush.dao.entity_dao.AddressDAO;
import org.javarush.entity.*;
import org.javarush.repository.RepositoryFactoryDB;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class EntityService {
    private final InitEntityDAO initEntityDAO;
    private final SessionFactory sessionFactory;

    public EntityService(InitEntityDAO initEntityDAO, SessionFactory sessionFactory) {
        this.initEntityDAO = initEntityDAO;
        this.sessionFactory = sessionFactory;
    }

    public Customer createCustomer() {
        try (Session session = sessionFactory.getCurrentSession()){
            session.beginTransaction();
            Store store = initEntityDAO.getStoreDAO().getItems(0, 1).get(0);
            City city = initEntityDAO.getCityDAO().getByName("Kragujevac");
            Address address = new Address();
            address.setAddress("Infinity str, 48");
            address.setPhone("777-999-888");
            address.setCity(city);
            address.setDistrict("district new");
            initEntityDAO.getAddressDAO().save(address);

            Customer customer = new Customer();
            customer.setStore(store);
            customer.setActive(true);
            customer.setEmail("test1@test1.com");
            customer.setAddress(address);
            customer.setStore(store);
            customer.setFirstName("Kolli");
            customer.setLastName("Stafford");

            initEntityDAO.getCustomerDAO().save(customer);

            session.getTransaction().commit();
            return customer;
        }
    }

    public void returnFilmToStore() {
        try (Session session = sessionFactory.getCurrentSession()){
            session.beginTransaction();

            Rental rental = initEntityDAO.getRentalDAO().getAnyReturnedFilm();
            rental.setReturnDate(LocalDateTime.now());
            initEntityDAO.getRentalDAO().save(rental);

            session.getTransaction().commit();
        }
    }


    public void customerRentInventory(Customer customer) {
        try (Session session = sessionFactory.getCurrentSession()){
            session.beginTransaction();

            Film film = initEntityDAO.getFilmDAO().getFirstAvailableFilmForRent();
            Store store = initEntityDAO.getStoreDAO().getItems(0, 1).get(0);

            Inventory inventory = new Inventory();
            inventory.setFilm(film);
            inventory.setStore(store);
            initEntityDAO.getInventoryDAO().save(inventory);

            Staff staff = store.getStaff();

            Rental rental = new Rental();
            rental.setCustomer(customer);
            rental.setRentalDate(LocalDateTime.now());
            rental.setInventory(inventory);
            rental.setStaff(staff);
            initEntityDAO.getRentalDAO().save(rental);

            Payment payment = new Payment();
            payment.setRental(rental);
            payment.setPaymentDate(LocalDateTime.now());
            payment.setStaff(staff);
            payment.setCustomer(customer);
            payment.setAmount(BigDecimal.valueOf(55.77));
            initEntityDAO.getPaymentDAO().save(payment);

            session.getTransaction().commit();
        }
    }
}
