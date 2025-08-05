package com.cjc.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cjc.app.model.Product;
import com.cjc.app.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	private ProductRepository productRepository;

	@Override
	public Product saveProduct(Product product) {
		Product savedproduct = productRepository.save(product);
		return savedproduct;
	}

	@Override
	public Product getProduct(int id) {

		Optional<Product> optional = productRepository.findById(id);

		if (optional.isPresent()) {
			Product product = optional.get();

			return product;
		}
		return null;
	}

	@Override
	public void deleteProduct(int id) {
		productRepository.deleteById(id);
	}

	@Override
	public List<Product> getProducts() {
		List<Product> list = productRepository.findAll();
		return list;
	}

	@Override
	public Product updateProduct(int id, Product product) {

		boolean flag = productRepository.existsById(id);

		if (flag) {
			product.setPid(id);
			Product updatedProduct = productRepository.save(product);
			return updatedProduct;
		}
		return null;
	}
}
