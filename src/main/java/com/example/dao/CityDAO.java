
package com.example.dao;

import com.example.entity.City;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class CityDAO {

    public void saveCity(City city) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(city);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public City getCity(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(City.class, id);
        }
    }

    public List<City> getAllCities() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<City> query = session.createQuery("from City", City.class);
            return query.list();
        }
    }

    public List<City> getCitiesByCountry(Long countryId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<City> query = session.createQuery("from City where country.id = :countryId", City.class);
            query.setParameter("countryId", countryId);
            return query.list();
        }
    }
}
