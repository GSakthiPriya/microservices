package com.wipro.product.controller;



import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
//import org.jboss.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wipro.product.entity.Product;
import com.wipro.product.entity.dto.Coupon;
import com.wipro.product.restclient.CouponClient;
import com.wipro.product.service.ProductServiceImpl;

import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
//import io.github.resilience4j.retry.annotation.Retry;
// http://localhost:8090/productapi
@RestController
@RequestMapping("/productapi")
public class ProductController {
	@Autowired
	private CouponClient couponClient;
    @Autowired
	private ProductServiceImpl service;
  //  private Logger log=Logger.getLogger(ProductController.class);
    private static final Logger logger = LoggerFactory.getLogger(ProductController.class);
    
	@PostMapping
	//@Retry(name="product-api",fallbackMethod="handleError")
	@CircuitBreaker(name="product-api",fallbackMethod="handleError")
	//@RateLimiter(name="product-api")
	public Product saveProduct(@RequestBody Product product) {
		logger.info("calling couponcode");
	 Coupon coupon=	couponClient.getCouponByCode(product.getCouponCode());
	 logger.info("after calling couponcode");
	 product.setPrice(product.getPrice()-coupon.getDiscount());
		return service.saveProduct(product);
	}
	@GetMapping("/sample")
	@RateLimiter(name="sample-api")
	@Bulkhead(name="sample-api")
	public String showRateLimiter() {
		String couponCode="WEL2021";
		 Coupon coupon=	couponClient.getCouponByCode(couponCode);
		return "ratelimit";
	}
	public Product handleError(Product product,Exception exception) {
		System.out.println("inside the handle error");
		return product;
	}
}
