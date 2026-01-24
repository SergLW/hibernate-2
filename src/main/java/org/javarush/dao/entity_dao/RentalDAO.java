package org.javarush.dao.entity_dao;

import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.javarush.dao.AbstractDAO;
import org.javarush.entity.Rental;
import org.javarush.repository.RepositoryFactoryDB;

public class RentalDAO extends AbstractDAO<Rental> {

    public RentalDAO(SessionFactory sessionFactory) {
        super(Rental.class, sessionFactory);
    }

    public Rental getAnyReturnedFilm() {
        Query<Rental> query = getCurrentSession().createQuery("select r from Rental r where r.returnDate is null", Rental.class);
        query.setMaxResults(1);
        return query.getSingleResult();
    }
}
