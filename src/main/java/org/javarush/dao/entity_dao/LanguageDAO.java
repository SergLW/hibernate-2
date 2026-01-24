package org.javarush.dao.entity_dao;

import org.hibernate.SessionFactory;
import org.javarush.dao.AbstractDAO;
import org.javarush.entity.Language;
import org.javarush.repository.RepositoryFactoryDB;

public class LanguageDAO extends AbstractDAO<Language> {

    public LanguageDAO(SessionFactory sessionFactory) {
        super(Language.class, sessionFactory);
    }
}
