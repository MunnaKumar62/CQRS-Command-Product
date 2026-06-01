package com.javatech.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.javatech.dto.ProductEvent;
import com.javatech.entiry.Product;
import com.javatech.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {

	@Autowired
	private ProductService productService;
	
	
	
	
	//	http://localhost:9090/product
	@PostMapping
	public Product createProduct(@RequestBody ProductEvent productEvent) {
		return productService.createProduct(productEvent);
	}

	//http://localhost:9090/product/4
	@PutMapping("/{id}")
	public Product updateProduct(@PathVariable Integer id, @RequestBody ProductEvent productEvent) {
		return productService.updateProduct(id, productEvent);
	}
	
	//----------------------------- KAFKA
	@GetMapping("/publish/{message}")
	public ResponseEntity<?> pulismessage(@PathVariable String message){
		try {
			productService.sendMessageToTopic(message);
			System.out.println("message :: " + message);
			return ResponseEntity.ok("message Publis successfully");
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("INTERNAL_SERVER_ERROR");
		}
	}
	
/*	
	@PostMapping("/create")
	public Product createProduct(@RequestBody Product product) {
		
		return productService.createProduct(product);
	}
	
	
	//	http://localhost:9090/product/update/2
	//  http://localhost:9090/product/update1/3
	@PutMapping("/update/{id}")
	public Product updateProduct(@PathVariable Integer id, @RequestBody Product product) {
		Product updatedproduct=productService.updateProduct(id,product);
		return updatedproduct;
	}
	
	//	--------------------------------
	
	//	http://localhost:9090/product/create1
	@PostMapping("/create1")
	public Product createProduct1(@RequestBody ProductEvent productEvent) {
		
		return productService.createProduct1(productEvent);
	}
	
	//  http://localhost:9090/product/update1/3
	@PutMapping("/update1/{id}")
	public Product updateProduct1(@PathVariable Integer id, @RequestBody ProductEvent productEvent) {
		Product updatedproduct=productService.updateProduct1(id,productEvent);
		return updatedproduct;
	}
*/	
	
}
