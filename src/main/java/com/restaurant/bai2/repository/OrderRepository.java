package com.restaurant.bai2.repository;

import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {
    public String getOrdersByCategory(String category){
        return "Danh sach don hang theo danh muc: " + category;
    }

    public String getAllOrders() {
        return "Danh sach toan bo don hang";
    }

    public String getOrderById(Long id) {
        return "Thong tin don hang voi ID: " + id;
    }
}
