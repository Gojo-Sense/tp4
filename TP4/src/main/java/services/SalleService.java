package services;

import DAO.IDAO;
import entities.Salle;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

import java.util.List;

public class SalleService implements IDAO<Salle> {

    @Override
    public boolean create(Salle room) {
        Session session = null;
        Transaction transaction = null;
        boolean success = false;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            session.save(room);
            transaction.commit();
            success = true;
        } catch (HibernateException ex) {
            if(transaction != null)
                transaction.rollback();
            ex.printStackTrace();
        } finally {
            if(session != null)
                session.close();
        }
        return success;
    }

    @Override
    public boolean delete(Salle room) {
        Session session = null;
        Transaction transaction = null;
        boolean success = false;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            session.delete(room);
            transaction.commit();
            success = true;
        } catch (HibernateException ex) {
            if(transaction != null)
                transaction.rollback();
            ex.printStackTrace();
        } finally {
            if(session != null)
                session.close();
        }
        return success;
    }

    @Override
    public boolean update(Salle room) {
        Session session = null;
        Transaction transaction = null;
        boolean success = false;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            session.update(room);
            transaction.commit();
            success = true;
        } catch (HibernateException ex) {
            if(transaction != null)
                transaction.rollback();
            ex.printStackTrace();
        } finally {
            if(session != null)
                session.close();
        }
        return success;
    }

    @Override
    public Salle findById(int id) {
        Session session = null;
        Transaction transaction = null;
        Salle room = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            room = session.get(Salle.class, id);
            transaction.commit();
        } catch (HibernateException ex) {
            if(transaction != null)
                transaction.rollback();
            ex.printStackTrace();
        } finally {
            if(session != null)
                session.close();
        }
        return room;
    }

    @Override
    public List<Salle> findAll() {
        Session session = null;
        Transaction transaction = null;
        List<Salle> rooms = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            rooms = session.createQuery("from Salle", Salle.class).list();
            transaction.commit();
        } catch (HibernateException ex) {
            if(transaction != null)
                transaction.rollback();
            ex.printStackTrace();
        } finally {
            if(session != null)
                session.close();
        }
        return rooms;
    }
}