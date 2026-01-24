package org.javarush.service;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.javarush.dao.InitEntityDAO;
import org.javarush.dao.entity_dao.ActorDAO;
import org.javarush.dao.entity_dao.AddressDAO;
import org.javarush.entity.Address;
import org.javarush.entity.City;
import org.javarush.entity.Customer;
import org.javarush.entity.Store;
import org.javarush.repository.RepositoryFactoryDB;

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
            address.setAddress("Inline str, 48");
            address.setPhone("777-999-999");
            address.setCity(city);
            address.setDistrict("district");
            initEntityDAO.getAddressDAO().save(address);

            Customer customer = new Customer();
            customer.setStore(store);
            customer.setActive(true);
            customer.setEmail("test@test.com");
            customer.setAddress(address);
            customer.setStore(store);
            customer.setFirstName("Vasiliy");
            customer.setLastName("Prtrov");

            initEntityDAO.getCustomerDAO().save(customer);

            session.getTransaction().commit();
            return customer;
        }
    }



}
