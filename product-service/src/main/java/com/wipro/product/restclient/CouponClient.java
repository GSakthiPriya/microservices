package com.wipro.product.restclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.wipro.product.entity.dto.Coupon;

@FeignClient("COUPON-SERVICE")
public interface CouponClient {
	@GetMapping("/couponapi/{couponcode}")
	public Coupon getCouponByCode(@PathVariable("couponcode") String couponCode);
}
