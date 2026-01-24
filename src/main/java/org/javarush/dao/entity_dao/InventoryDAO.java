package org.javarush.dao.entity_dao;

import org.hibernate.SessionFactory;
import org.javarush.dao.AbstractDAO;
import org.javarush.entity.Inventory;
import org.javarush.repository.RepositoryFactoryDB;

public class InventoryDAO extends AbstractDAO<Inventory> {

    public InventoryDAO(SessionFactory sessionFactory) {
        super(Inventory.class, sessionFactory);
    }
}
