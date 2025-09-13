package com.mobile.service;

import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mobile.entity.MobileEntity;
import com.mobiledao.MobileDao;

@Service 
public class MobileService {
	@Autowired
	MobileDao md;
	public String postAll(List<MobileEntity> a)
	{
		return md.postAll(a);
		
	}
public List<MobileEntity> getAll() {
return md.getAll();
}
 

	
	public String putvalue(MobileEntity m, Integer a) {
		return md.putValue(m, a);
	}
	
	public MobileEntity getId(Integer a) {
		  
		return md.getId(a);
	}
	public String putval( MobileEntity m, Integer a) {

		return md.putVal(m, a);
	}
	public String delete(MobileEntity m, Integer a) {
		
		return md.delete(m,a);
	}
	public MobileEntity getMax() {
		List<MobileEntity> x=md.getAll();
		return x.stream().max(Comparator.comparing(MobileEntity::getPrice)).get();
	}

}
