package org.jsp.spring.merchant.service;

import java.util.List;
import java.util.Optional;

import org.jsp.spring.merchant.dao.MerchantDao;
import org.jsp.spring.merchant.dao.ProductDao;
import org.jsp.spring.merchant.dto.Merchant;
import org.jsp.spring.merchant.dto.Product;
import org.jsp.spring.merchant.dto.ResponseStructure;
import org.jsp.spring.merchant.exception.IdNotFoundException;
import org.jsp.spring.merchant.exception.MerchantNotFoundException;
import org.jsp.spring.merchant.exception.ProductNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


import jakarta.el.PropertyNotFoundException;

@Service
public class ProductService {
//	@Autowired
//	private ProductDao productDao;
//	
//	@Autowired
//	private MerchantDao merchantDao;
//
//	public ResponseEntity<ResponseStructure<Product>> saveProduct(Product product,int merchant_id) {
//		Optional<Merchant> recMerchant=merchantDao.findById(merchant_id);
//		ResponseStructure<Product> structure=new ResponseStructure<>();
//		if(recMerchant.isPresent())
//		{
//			Merchant merchant=recMerchant.get();
//			merchant.getProducts().add(product);
//			product.setMerchant(merchant);
//			structure.setData(productDao.saveProduct(product));
//			structure.setMessage("product added");
//			structure.setStatusCode(HttpStatus.CREATED.value());
//			return new ResponseEntity<ResponseStructure<Product>>(structure,null, HttpStatus.CREATED.value());
//		}
//		throw new IdNotFoundException();
//	}
//	
//	public ResponseEntity<ResponseStructure<Product>> findById(int id) {
//		Optional<Product> recProduct=productDao.findById(id);
//		ResponseStructure<Product> structure=new ResponseStructure<>();
//		if(recProduct.isPresent())
//		{
//			structure.setData(recProduct.get());
//			structure.setMessage("product found");
//			structure.setStatusCode(HttpStatus.OK.value());
//			return new ResponseEntity<ResponseStructure<Product>>(structure,null, HttpStatus.CREATED.value());
//		}
//		throw new PropertyNotFoundException("Invalid product id");
//	}
//	
//	public ResponseEntity<ResponseStructure<List<Product>>> findBybrand(String brand) {
//		List<Product> recProduct=productDao.findByBrand(brand);
//		ResponseStructure<Product> structure=new ResponseStructure<>();
//		if (recProduct.size() > 0) {
//			structure.setMessage("List of Products with entered name ");
//			structure.setStatusCode(HttpStatus.OK.value());
//			return new ResponseEntity<ResponseStructure<List<Product>>>(HttpStatus.OK);
//		}
//		structure.setMessage("No Merchant found with the entered name ");
//		structure.setStatusCode(HttpStatus.NOT_FOUND.value());
//		return new ResponseEntity<ResponseStructure<List<Product>>>(HttpStatus.NOT_FOUND);
//	}
	@Autowired
	private ProductDao productDao;
	@Autowired
	private MerchantDao merchantDao;

	public ResponseEntity<ResponseStructure<Product>> saveProduct(Product product, int merchant_id) {
		Optional<Merchant> recMerchant = merchantDao.findById(merchant_id);
		if (recMerchant.isPresent()) {
			Merchant merchant = recMerchant.get();
			product.setMerchant(merchant);// Assigning Merchant to Product
			merchant.getProducts().add(product);// Assigning Product to Merchant
			ResponseStructure<Product> structure = new ResponseStructure<>();
			structure.setData(productDao.saveProduct(product));// Adding Product
			merchantDao.saveMerchant(merchant);// Updating merchant
			structure.setMessage("Product added");
			structure.setStatusCode(HttpStatus.CREATED.value());
			return ResponseEntity.status(HttpStatus.CREATED).body(structure);
		}
		throw new MerchantNotFoundException("Cannot add product as Merchant Id is Invalid");
	}

	public ResponseEntity<ResponseStructure<Product>> updateProduct(Product product) {
		Optional<Product> recProduct = productDao.findById(product.getId());
		ResponseStructure<Product> structure = new ResponseStructure<>();
		if (recProduct.isPresent()) {
			Product dbProduct = recProduct.get();
			dbProduct.setBrand(product.getBrand());
			dbProduct.setCategory(product.getCategory());
			dbProduct.setName(product.getName());
			dbProduct.setDescription(product.getDescription());
			dbProduct.setCost(product.getCost());
			dbProduct.setImage_url(product.getImage_url());
			structure.setData(productDao.saveProduct(dbProduct));
			structure.setMessage("Product Updated");
			structure.setStatusCode(HttpStatus.ACCEPTED.value());
			return ResponseEntity.status(HttpStatus.ACCEPTED).body(structure);
		}
		throw new ProductNotFoundException("Cannot Update Product as Id is Invalid");
	}

	public ResponseEntity<ResponseStructure<List<Product>>> findByBrand(String brand) {
		ResponseStructure<List<Product>> structure = new ResponseStructure<>();
		List<Product> products = productDao.findByBrand(brand);
		if (products.isEmpty())
			throw new ProductNotFoundException("No Product Found with entered brand");
		structure.setData(products);
		structure.setMessage("List of Products with entered brand");
		structure.setStatusCode(HttpStatus.OK.value());
		return ResponseEntity.status(HttpStatus.OK).body(structure);
	}

	public ResponseEntity<ResponseStructure<List<Product>>> findByCategory(String category) {
		ResponseStructure<List<Product>> structure = new ResponseStructure<>();
		List<Product> products = productDao.findByCategory(category);
		if (products.isEmpty())
			throw new ProductNotFoundException("No Product Found with entered category");
		structure.setData(products);
		structure.setMessage("List of Products with entered category");
		structure.setStatusCode(HttpStatus.OK.value());
		return ResponseEntity.status(HttpStatus.OK).body(structure);
	}

	public ResponseEntity<ResponseStructure<List<Product>>> findByName(String name) {
		ResponseStructure<List<Product>> structure = new ResponseStructure<>();
		List<Product> products = productDao.findByName(name);
		if (products.isEmpty())
			throw new ProductNotFoundException("No Product Found with entered name");
		structure.setData(products);
		structure.setMessage("List of Products with entered name");
		structure.setStatusCode(HttpStatus.OK.value());
		return ResponseEntity.status(HttpStatus.OK).body(structure);
	}

	public ResponseEntity<ResponseStructure<List<Product>>> findAll() {
		ResponseStructure<List<Product>> structure = new ResponseStructure<>();
		List<Product> products = productDao.findAll();
		structure.setData(products);
		structure.setMessage("List of All Products");
		structure.setStatusCode(HttpStatus.OK.value());
		return ResponseEntity.status(HttpStatus.OK).body(structure);
	}

	public ResponseEntity<ResponseStructure<Product>> findById(int id) {
		Optional<Product> recProduct = productDao.findById(id);
		ResponseStructure<Product> structure = new ResponseStructure<>();
		if (recProduct.isPresent()) {
			structure.setData(recProduct.get());
			structure.setMessage("Product found");
			structure.setStatusCode(HttpStatus.OK.value());
			return ResponseEntity.status(HttpStatus.OK).body(structure);
		}
		throw new ProductNotFoundException("Cannot Update Product as Id is Invalid");
	}

	public ResponseEntity<ResponseStructure<List<Product>>> findByMerchantId(int merchant_id) {
		ResponseStructure<List<Product>> structure = new ResponseStructure<>();
		List<Product> products = productDao.findByMerchantId(merchant_id);
		if (products.isEmpty())
			throw new ProductNotFoundException("No Product Found for entered Merchant Id");
		structure.setData(products);
		structure.setMessage("List of Products for entered Merchant Id");
		structure.setStatusCode(HttpStatus.OK.value());
		return ResponseEntity.status(HttpStatus.OK).body(structure);
	}

	public ResponseEntity<ResponseStructure<List<Product>>> findByMerchantPhoneAndPassword(long phone,
			String password) {
		ResponseStructure<List<Product>> structure = new ResponseStructure<>();
		List<Product> products = productDao.findByMerchantPhoneAndPassword(phone, password);
		if (products.isEmpty())
			throw new ProductNotFoundException("No Product Found for entered Merchant");
		structure.setData(products);
		structure.setMessage("List of Products for entered phone number and password");
		structure.setStatusCode(HttpStatus.OK.value());
		return ResponseEntity.status(HttpStatus.OK).body(structure);
	}

	public ResponseEntity<ResponseStructure<List<Product>>> findBetween(double min, double max) {
		ResponseStructure<List<Product>> structure = new ResponseStructure<>();
		List<Product> products = productDao.findBetween(min, max);
		if (products.isEmpty())
			throw new ProductNotFoundException("No Products Found in entered price range");
		structure.setData(products);
		structure.setMessage("List of Products between entered price range");
		structure.setStatusCode(HttpStatus.OK.value());
		return ResponseEntity.status(HttpStatus.OK).body(structure);
	}
}
