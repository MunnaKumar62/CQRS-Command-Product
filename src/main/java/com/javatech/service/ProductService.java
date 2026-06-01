package com.javatech.service;

import java.util.concurrent.CompletableFuture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import com.javatech.dto.ProductEvent;
import com.javatech.entiry.Product;
import com.javatech.repository.ProductRepository;

@Service
public class ProductService {
	
	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	KafkaTemplate<String, Object> kafkaTemplate;
	
	public Product createProduct(ProductEvent productEvent){
        Product productDO = productRepository.save(productEvent.getProduct());
        ProductEvent event=new ProductEvent("CreateProduct", productDO);
        kafkaTemplate.send("product-event-topic", event);
        return productDO;
    }

    public Product updateProduct(Integer id,ProductEvent productEvent){
        Product existingProduct = productRepository.findById(id).get();
        Product newProduct=productEvent.getProduct();
        existingProduct.setName(newProduct.getName());
        existingProduct.setPrice(newProduct.getPrice());
        existingProduct.setDescription(newProduct.getDescription());
        Product productDO = productRepository.save(existingProduct);
        ProductEvent event=new ProductEvent("UpdateProduct", productDO);
        kafkaTemplate.send("product-event-topic", event);
        return productDO;
    }

	
    
    //KAFKA
	public void sendMessageToTopic(String message) {
		CompletableFuture<SendResult<String,Object>> future = kafkaTemplate.send("javatechie-demo-3", message);
		future.whenComplete((result,exc)->{
			int partition = result.getRecordMetadata().partition();
			System.out.println("partition :: "+partition);
			if(exc==null) {
				System.out.println("Sent MEssage=["+message+"] with offset=["+result.getRecordMetadata().offset());
			}else {
				System.out.println("unable to sent Message=["+message+"] due to =["+exc.getMessage());
				
			}
		});
		
	}

	
/*	
	public Product createProduct(ProductEvent productEvent){
        Product productDO = productRepository.save(productEvent.getProduct());
        ProductEvent event=new ProductEvent("CreateProduct", productDO);
        kafkaTemplate.send("product-event-topic", event);
        return productDO;
    }

    public Product updateProduct(Integer id,ProductEvent productEvent){
        Product existingProduct = productRepository.findById(id).get();
        Product newProduct=productEvent.getProduct();
        existingProduct.setName(newProduct.getName());
        existingProduct.setPrice(newProduct.getPrice());
        existingProduct.setDescription(newProduct.getDescription());
        Product productDO = productRepository.save(existingProduct);
        ProductEvent event=new ProductEvent("UpdateProduct", productDO);
        kafkaTemplate.send("product-event-topic", event);
        return productDO;
    }
*/	
/*
	public Product createProduct(Product product) {
		
		return productRepository.save(product);
	}


	public Product updateProduct(Integer id, Product product) {
		Product existingproduct = productRepository.findById(id).get();
		existingproduct.setProductId(id);
		existingproduct.setName(product.getName());
		existingproduct.setDescription(product.getDescription());
		existingproduct.setPrice(product.getPrice());
		
		productRepository.save(existingproduct);
		return existingproduct;
	}
	
	//----------------------------------
	public Product createProduct1(ProductEvent productEvent) {
		Product productDto = productRepository.save(productEvent.getProduct());
		ProductEvent event = new ProductEvent("CreateProduct", productDto);
		kafkaTemplate.send("product-event-topic",event);
		
		return productDto;
	}

	public Product updateProduct1(Integer id, ProductEvent productEvent) {
		Product existingproduct = productRepository.findById(id).get();
		
		Product newProduct = productEvent.getProduct();
		existingproduct.setProductId(id);
		existingproduct.setName(newProduct.getName());
		existingproduct.setDescription(newProduct.getDescription());
		existingproduct.setPrice(newProduct.getPrice());
		
		Product productDto = productRepository.save(existingproduct);
		ProductEvent event= new ProductEvent("UpdateProduct", productDto);
		kafkaTemplate.send("product-event-topic", event);
		return productDto;
	}
*/

}
