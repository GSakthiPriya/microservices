package com.wipro.coupon.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wipro.coupon.entity.Coupon;
import com.wipro.coupon.service.CouponServiceImpl;
@RestController
@RequestMapping("/couponapi")
public class CouponController {
    @Autowired
	private CouponServiceImpl service;
	@PostMapping
	public Coupon saveCoupon(@RequestBody Coupon coupon) {
		return service.saveCoupon(coupon);
	}
	@GetMapping("/{couponcode}")
	public Coupon getCouponByCode(@PathVariable("couponcode") String couponCode) {
		System.out.println("server 1");
		return service.getCouponByCode(couponCode);
	}
}
