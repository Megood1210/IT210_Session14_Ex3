package com.session14.bai3.repository;

import com.session14.bai3.config.HibernateConfig;
import com.session14.bai3.entity.Product;
import org.hibernate.Session;

public class ProductRepository {
    public Product findById(Long id) {
        Session session = HibernateConfig.getSessionFactory().openSession();
        Product p = session.get(Product.class, id);
        session.close();
        return p;
    }

    public void update(Product p, Session session) {
        session.merge(p);
    }
}