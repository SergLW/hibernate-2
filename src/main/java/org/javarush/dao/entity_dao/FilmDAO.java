package org.javarush.dao.entity_dao;

import org.hibernate.SessionFactory;
import org.javarush.dao.AbstractDAO;
import org.javarush.entity.Film;
import org.javarush.repository.RepositoryFactoryDB;

public class FilmDAO extends AbstractDAO<Film> {

    public FilmDAO(SessionFactory sessionFactory) {
        super(Film.class, sessionFactory);
    }
}
