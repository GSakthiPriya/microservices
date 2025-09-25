package com.wipro.coupon.service;

import com.wipro.coupon.entity.Coupon;

public interface CouponService {
	Coupon saveCoupon(Coupon coupon);
	Coupon getCouponByCode(String couponCode);
}
