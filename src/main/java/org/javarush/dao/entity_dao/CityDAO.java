package org.javarush.dao.entity_dao;

import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.javarush.dao.AbstractDAO;
import org.javarush.entity.City;
import org.javarush.repository.RepositoryFactoryDB;

public class CityDAO extends AbstractDAO<City> {

    public CityDAO(SessionFactory sessionFactory) {
        super(City.class, sessionFactory);
    }

    public City getByName(String name) {
        Query<City> query = getCurrentSession().createQuery("select c from City c where c.city = :Name", City.class);
        query.setParameter("Name", name);
        query.setMaxResults(1);
        return query.getSingleResult();
    }
}
