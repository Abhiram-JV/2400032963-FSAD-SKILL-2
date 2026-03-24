package com.klu.hibernate;

import com.klu.hibernate.dao.ProductDAO;
import com.klu.hibernate.entity.Product;

public class App {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        dao.saveProduct(new Product("Laptop", "Dell", 55000, 10));
        dao.saveProduct(new Product("Mobile", "Samsung", 25000, 20));
        dao.saveProduct(new Product("Headphones", "Sony", 3000, 50));

        System.out.println(dao.getProduct(1));

        dao.updateProduct(1, 60000, 8);

        dao.deleteProduct(3);
    }
}