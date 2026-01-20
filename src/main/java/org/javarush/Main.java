package org.javarush;

import org.hibernate.Session;
import org.javarush.repository.RepositoryDB;

public class Main {

    public static void main(String[] args) {
        try (Session session = RepositoryDB.getSessionFactory().openSession()) {
            System.out.println("Session opened");
        }
    }
}
