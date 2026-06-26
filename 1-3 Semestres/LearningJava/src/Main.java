import java.util.ArrayList;
import java.util.List;

import models.ProductEntity;
import models.UserEntity;
import services.ProductServices;
import services.UserServices;

public class Main {
	public static void main(String[] args) {
//		List<UserEntity> users = new ArrayList<>();
//		UserServices userService = new UserServices();
//		UserEntity user = userService.create();
//		users.add(user);
//		for (UserEntity userEntity : users) {
//			System.out.println(userEntity);
//		}
		
		
		List<ProductEntity> products = new ArrayList<>();
		ProductServices productServices = new ProductServices();
		ProductEntity product1 = productServices.create("001", "Arroz", 5.4);
		ProductEntity product2 = productServices.create("002", "Arroz", 5.4);
		ProductEntity product3 = productServices.create("003", "Arroz", 5.4);
		ProductEntity product4 = productServices.create("004", "Arroz", 5.4);
		ProductEntity product5 = productServices.create("005", "Arroz", 5.4);

		products.add(product1);
		products.add(product2);
		products.add(product3);
		products.add(product4);
		products.add(product5);
		for (ProductEntity productEntity : products) {
			System.out.println(productEntity);
		}
	}
	
}
