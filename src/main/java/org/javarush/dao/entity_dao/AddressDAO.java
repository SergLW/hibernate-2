package org.javarush.dao.entity_dao;

import org.hibernate.SessionFactory;
import org.javarush.dao.AbstractDAO;
import org.javarush.entity.Address;
import org.javarush.repository.RepositoryFactoryDB;

public class AddressDAO extends AbstractDAO<Address> {

    public AddressDAO(SessionFactory sessionFactory) {
        super(Address.class, sessionFactory);
    }
}
