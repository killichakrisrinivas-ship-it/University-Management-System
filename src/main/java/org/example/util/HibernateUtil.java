package org.example.util;

import org.example.entity.*;

import org.hibernate.SessionFactory;

import org.hibernate.cfg.Configuration;

public class HibernateUtil {
    private static SessionFactory sessionFactory ;

static{
    Configuration cfg = new Configuration().
            addAnnotatedClass(Student.class).
            addAnnotatedClass(Department.class).
            addAnnotatedClass(Course.class).
            addAnnotatedClass(Person.class).
            addAnnotatedClass(Professor.class).
            configure();

    sessionFactory = cfg.buildSessionFactory();
}

    public static SessionFactory getSessionFactory() {
    return sessionFactory;
    }
}
