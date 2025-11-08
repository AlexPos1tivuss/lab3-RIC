
package com.example.dao;

import com.example.entity.Country;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class CountryDAO {

    public void saveCountry(Country country) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(country);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public Country getCountry(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Country.class, id);
        }
    }

    public Country getCountryByCode(String code) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Country> query = session.createQuery("from Country where code = :code", Country.class);
            query.setParameter("code", code);
            return query.uniqueResult();
        }
    }

    public List<Country> getAllCountries() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Country> query = session.createQuery("from Country", Country.class);
            return query.list();
        }
    }
}
