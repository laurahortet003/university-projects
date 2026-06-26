package services;

import models.ProductEntity;

public class ProductServices {

	public ProductEntity create(String code, String name, Double price) {
		ProductEntity product = new ProductEntity();
		product.setCode(code);
		product.setName(name);
		product.setPrice(price);
		
		return product;
	}
}
