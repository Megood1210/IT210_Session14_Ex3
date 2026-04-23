package com.session14.bai3.repository;

import com.session14.bai3.entity.Order;
import org.hibernate.Session;

public class OrderRepository {
    public void save(Order o, Session session) {
        session.persist(o);
    }
}