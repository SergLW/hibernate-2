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
import java.time.Year;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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

    public void newFilmWasMade() {
        try (Session session = sessionFactory.getCurrentSession()){
            session.beginTransaction();

            Language language = initEntityDAO.getLanguageDAO().getItems(0, 20).stream().unordered().findAny().get();
            List<Category> categories = initEntityDAO.getCategoryDAO().getItems(0, 5);
            List<Actor> actors = initEntityDAO.getActorDAO().getItems(0, 20);

            Film film = new Film();
            film.setActors(new HashSet<>(actors));
            film.setRating(Rating.NC17);
            film.setSpecialFeatures(Set.of(Feature.TRAILERS, Feature.BEHIND_THE_SCENES));
            film.setLength((short) 123);
            film.setReplacementCost(BigDecimal.TEN);
            film.setRentalRate(BigDecimal.ZERO);
            film.setLanguage(language);
            film.setDescription("new cool film");
            film.setTitle("scary all movie");
            film.setRentalDuration((byte) 44);
            film.setOriginalLanguage(language);
            film.setCategories(new HashSet<>(categories));
            film.setYear(Year.now());
            initEntityDAO.getFilmDAO().save(film);

            FilmText filmText = new FilmText();
            filmText.setId(film.getId());
            filmText.setFilm(film);
            filmText.setDescription("new cool scary film");
            filmText.setTitle("scary all movie");
            initEntityDAO.getFilmTextDAO().save(filmText);

            session.getTransaction().commit();
        }
    }
}
