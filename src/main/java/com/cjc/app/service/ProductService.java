package com.cjc.app.service;

import java.util.List;

import com.cjc.app.model.Product;

public interface ProductService {

	Product saveProduct(Product product);

	Product getProduct(int id);

	void deleteProduct(int id);

	List<Product> getProducts();

	Product updateProduct(int id, Product product);

}
