package org.example.dao;

import org.example.entity.Professor;
import org.example.util.HibernateUtil;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class ProfessorDAOImpl implements ProfessorDAO {

    private static final SessionFactory sessionFactory = HibernateUtil.getSessionFactory();

    // add to ProfessorDAOImpl — same try/commit/rollback pattern as StudentDAOImpl
    @Override
    public void addProfessor(Professor professor) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            session.persist(professor);
            transaction.commit();
        } catch (HibernateException e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    @Override
    public Professor getProfessorById(int id) {
        try (Session session = sessionFactory.openSession()) {
            return session.find(Professor.class, id);
        }
    }

    @Override
    public void updateProfessor(Professor professor) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            session.merge(professor);
            transaction.commit();
        } catch (HibernateException e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    @Override
    public void deleteProfessor(int id) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            Professor p = session.find(Professor.class, id);
            if (p != null) session.remove(p);
            transaction.commit();
        } catch (HibernateException e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
    @Override
    public List<Professor> getProfessorsBySalary(double salary) {
        try (Session session = sessionFactory.openSession()) {
            Query<Professor> query = session.createQuery(
                    "FROM Professor p WHERE p.salary = :salary", Professor.class);
            query.setParameter("salary", salary);
            return query.list();
        }
    }

    @Override
    public List<Professor> getProfessorsByDepartment(int departmentId) {
        try (Session session = sessionFactory.openSession()) {
            Query<Professor> query = session.createQuery(
                    "FROM Professor p WHERE p.department.id = :deptId", Professor.class);
            query.setParameter("deptId", departmentId);
            return query.list();
        }
    }

    @Override
    public Professor getProfessorBySpecialization(String specialization) {
        try (Session session = sessionFactory.openSession()) {
            Query<Professor> query = session.createQuery(
                    "FROM Professor p WHERE p.specialization = :spec", Professor.class);
            query.setParameter("spec", specialization);
            query.setMaxResults(1);
            return query.uniqueResultOptional().orElse(null);
        }
    }

    @Override
    public List<Professor> getProfessorsOrderBySalary() {
        try (Session session = sessionFactory.openSession()) {
            Query<Professor> query = session.createQuery(
                    "FROM Professor p ORDER BY p.salary DESC", Professor.class);
            return query.list();
        }
    }

    @Override
    public double getAverageSalary() {
        try (Session session = sessionFactory.openSession()) {
            Query<Double> query = session.createQuery(
                    "SELECT AVG(p.salary) FROM Professor p", Double.class);
            Double avg = query.uniqueResult();
            return avg != null ? avg : 0.0;
        }
    }
    @Override
    public List<Professor> getAllProfessors() {
        try (Session session = sessionFactory.openSession()) {
            Query<Professor> query = session.createQuery(
                    "FROM Professor", Professor.class);
            return query.list();
        }
    }
}