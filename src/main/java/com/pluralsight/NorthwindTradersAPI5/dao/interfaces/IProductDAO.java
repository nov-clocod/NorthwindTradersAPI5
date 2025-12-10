package com.pluralsight.NorthwindTradersAPI5.dao.interfaces;

import com.pluralsight.NorthwindTradersAPI5.models.Product;

import java.util.List;

public interface IProductDAO {

    List<Product> getAllProducts();

    Product getProductByID(int productID);

    Product addProduct(Product product);

    void update(int productID, Product product);
}
