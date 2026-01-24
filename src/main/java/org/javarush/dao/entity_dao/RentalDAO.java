package org.javarush.dao.entity_dao;

import org.hibernate.SessionFactory;
import org.javarush.dao.AbstractDAO;
import org.javarush.entity.Rental;
import org.javarush.repository.RepositoryFactoryDB;

public class RentalDAO extends AbstractDAO<Rental> {

    public RentalDAO(SessionFactory sessionFactory) {
        super(Rental.class, sessionFactory);
    }
}
