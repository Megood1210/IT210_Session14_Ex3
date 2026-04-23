package com.session14.bai3.config;

import com.session14.bai3.entity.Order;
import com.session14.bai3.entity.Product;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateConfig {

    private static final SessionFactory sessionFactory;

    static {
        try {
            Configuration cfg = new Configuration();

            cfg.addAnnotatedClass(Product.class);
            cfg.addAnnotatedClass(Order.class);

            cfg.setProperty("hibernate.connection.driver_class", "com.mysql.cj.jdbc.Driver");
            cfg.setProperty("hibernate.connection.url", "jdbc:mysql://localhost:3306/session14_db?useUnicode=true&characterEncoding=UTF-8");
            cfg.setProperty("hibernate.connection.username", "root");
            cfg.setProperty("hibernate.connection.password", "123456");

            cfg.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
            cfg.setProperty("hibernate.hbm2ddl.auto", "update");
            cfg.setProperty("hibernate.show_sql", "true");

            sessionFactory = cfg.buildSessionFactory();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}