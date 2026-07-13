package com.example.project.service;

import com.example.project.Dto.StoreDto;
import com.example.project.entity.Shop;
import com.example.project.repository.ShopRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class ShopService {

	@Autowired
	private ShopRepository repository;

	
	@Autowired
	private RestTemplate restTemplate;
	
	public List<Shop> saveShop(List<Shop> shop) {
		
		return repository.saveAll(shop);
	}

	public List<Shop> getAllShops() {
		return repository.findAll();
	}

	public Shop getShopById(Long id) {
		Shop shop=repository.findById(id).orElse(null);
		StoreDto store =
				restTemplate.getForObject(
				    "http://localhost:8084/store/" + shop.getStoreid(),
				    StoreDto.class
				);
		
		if (store != null) {
            shop.setPrice(store.getPrice());
		}
		return shop;
	}

	public String updateShop(Shop shop) {

		repository.save(shop);
		return "Shop Updated Successfully";

	}

	public String deleteShop(Long id) {

		repository.deleteById(id);
		return "Shop Deleted Successfully";

	}
}