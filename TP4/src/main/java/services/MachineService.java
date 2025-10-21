package services;

import DAO.IDAO;
import entities.Machine;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

import java.util.Date;
import java.util.List;

public class MachineService implements IDAO<Machine> {

    @Override
    public boolean create(Machine machine) {
        Session session = null;
        Transaction transaction = null;
        boolean success = false;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            session.save(machine);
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
    public boolean delete(Machine machine) {
        Session session = null;
        Transaction transaction = null;
        boolean success = false;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            session.delete(machine);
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
    public boolean update(Machine machine) {
        Session session = null;
        Transaction transaction = null;
        boolean success = false;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            session.update(machine);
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
    public Machine findById(int id) {
        Session session = null;
        Transaction transaction = null;
        Machine machine = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            machine = session.get(Machine.class, id);
            transaction.commit();
        } catch (HibernateException ex) {
            if(transaction != null)
                transaction.rollback();
            ex.printStackTrace();
        } finally {
            if(session != null)
                session.close();
        }
        return machine;
    }

    @Override
    public List<Machine> findAll() {
        Session session = null;
        Transaction transaction = null;
        List<Machine> machines = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            machines = session.createQuery("from Machine", Machine.class).list();
            transaction.commit();
        } catch (HibernateException ex) {
            if(transaction != null)
                transaction.rollback();
            ex.printStackTrace();
        } finally {
            if(session != null)
                session.close();
        }
        return machines;
    }

    public List<Machine> findBetweenDate(Date startDate, Date endDate) {
        Session session = null;
        Transaction transaction = null;
        List<Machine> machines = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            machines = session.getNamedQuery("findBetweenDate")
                    .setParameter("d1", startDate)
                    .setParameter("d2", endDate)
                    .list();
            transaction.commit();
        } catch (HibernateException ex) {
            if(transaction != null)
                transaction.rollback();
            ex.printStackTrace();
        } finally {
            if(session != null)
                session.close();
        }
        return machines;
    }
}