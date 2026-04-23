package com.session14.bai3.service;

import com.session14.bai3.config.HibernateConfig;
import com.session14.bai3.entity.Order;
import com.session14.bai3.entity.Product;
import com.session14.bai3.repository.OrderRepository;
import com.session14.bai3.repository.ProductRepository;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.StaleObjectStateException;

public class OrderService {
    private final ProductRepository productRepo = new ProductRepository();
    private final OrderRepository orderRepo = new OrderRepository();

    public String buyProduct(Long productId, int quantity) {

        Session session = HibernateConfig.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        try {
            Product product = session.find(Product.class, productId);
            if (product == null) {
                return "Sản phẩm không tồn tại";
            }

            if (product.getStock() < quantity) {
                return "Hết hàng";
            }

            product.setStock(product.getStock() - quantity);
            session.merge(product);

            Order order = new Order();
            order.setProductId(productId);
            order.setQuantity(quantity);
            session.persist(order);

            tx.commit();
            return "Mua thành công";

        } catch (StaleObjectStateException e) {
            tx.rollback();
            return "Hệ thống đang bận, vui lòng thử lại sau";

        } catch (Exception e) {
            tx.rollback();
            e.printStackTrace();
            return "Lỗi hệ thống: " + e.getMessage();
        } finally {
            session.close();
        }
    }
}