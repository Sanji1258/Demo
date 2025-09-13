package com.mobiledao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;

import com.mobile.Repository.MobileRepository;
import com.mobile.entity.MobileEntity;

@Repository

public class MobileDao {
	@Autowired
	MobileRepository mr;
	public String postAll(List<MobileEntity> a) {
		mr.saveAll(a);
		return "saved Successfully";
		
	}
	public List<MobileEntity> getAll()
	{
	return mr.findAll();
	}
	
	public MobileEntity getId(Integer a) 
	{
		 
		return mr.findById(a).orElse(null);
	}

	public String putValue(MobileEntity m, Integer a) {
	MobileEntity x=mr.findById(a).get();
	x.setBrand(m.getBrand());
	x.setPrice(m.getPrice());
	x.setSize(m.getSize());
	x.setColor(m.getColor());
	
	mr.save(x);
	return "Update successfully";
	
}
	
	public String putVal(MobileEntity m, Integer a) {
		MobileEntity x=mr.findById(a).get();
		
		x.setPrice(m.getPrice());
		
		
		mr.save(x);
		return "Update successfully";
	
}
	public String delete(MobileEntity m, Integer a) {
		MobileEntity s=mr.findById(a).get();
		
s.setPrice(m.getPrice());
		
		
		mr.deleteById(1);
		return "deleted successufully";
	} 
}
	


