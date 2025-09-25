package com.wipro.coupon.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.coupon.entity.Coupon;
import com.wipro.coupon.repository.CouponRepository;
@Service
public class CouponServiceImpl implements CouponService{
	@Autowired
	private CouponRepository couponRepository;
	@Override
	public Coupon saveCoupon(Coupon coupon) {
		return couponRepository.save(coupon);
	}
	@Override
	public Coupon getCouponByCode(String couponCode) {
		 Optional<Coupon> couponContainer=couponRepository.findById(couponCode);
		 if(couponContainer.isPresent())
		   return couponContainer.get();
		return null;
	}

}
