package com.cjc.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.cjc.app.model.Product;
import com.cjc.app.service.ProductService;

@RestController
public class ProductController {

	@Autowired
	private ProductService productService;

	// URL :-> POST : http://localhost:9090/addProduct

	@PostMapping(value = "/addProduct", consumes = { "application/xml", "application/json" }, produces = {
			"application/xml", "application/json" })
	public ResponseEntity<Product> saveProduct(@RequestBody Product product) {
		Product savedProduct = productService.saveProduct(product);
		return new ResponseEntity<Product>(savedProduct, HttpStatus.CREATED);
	}

	// URL :-> GET : http://localhost:9090/getProduct/{id}

	@GetMapping(value = "/getProduct/{id}", produces = { "application/xml", "application/json" })
	public ResponseEntity<Product> getProduct(@PathVariable int id) {
		Product product = productService.getProduct(id);

		if (product != null) {
			return new ResponseEntity<Product>(product, HttpStatus.OK);
		}

		return new ResponseEntity<Product>(HttpStatus.NO_CONTENT);
	}

	// URL :-> DELETE : http://localhost:9090/deleteProduct/{id}

	@DeleteMapping(value = "/deleteProduct/{id}")
	public ResponseEntity<Void> deleteProduct(@PathVariable int id) {
		productService.deleteProduct(id);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	}

	// URL :-> GET : http://localhost:9090/getProducts

	@GetMapping(value = "/getProducts")
	public ResponseEntity<List<Product>> getProducts() {
		List<Product> plist = productService.getProducts();
		return new ResponseEntity<List<Product>>(plist, HttpStatus.OK);
	}

	// URL :-> PUT : http://localhost:9090/updateProduct/{id}

	@PutMapping(value = "/updateProduct/{id}", produces = "application/xml")
	public ResponseEntity<Product> updateProduct(@PathVariable int id, @RequestBody Product product) {
		Product updatedProduct = productService.updateProduct(id, product);

		if (updatedProduct != null) {
			return new ResponseEntity<Product>(updatedProduct, HttpStatus.OK);
		}

		return new ResponseEntity<Product>(HttpStatus.NO_CONTENT);
	}

}
