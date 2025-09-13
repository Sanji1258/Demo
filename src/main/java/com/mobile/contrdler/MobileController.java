package com.mobile.contrdler;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mobile.entity.MobileEntity;
import com.mobile.service.MobileService;

@RestController
@RequestMapping(value="/mob/api")

public class MobileController {
	@Autowired
	MobileService ms;
	@PostMapping(value="/postvalue")
	public String postAll(@RequestBody List<MobileEntity> a)
	{
		return ms.postAll(a);
		
	}
	@GetMapping(value="/getvalue")
	public List<MobileEntity>getAll() {
		return ms.getAll();
		
	}
	@GetMapping(value="/getId/{a}")
	public MobileEntity getId(@PathVariable Integer a) {
		return ms.getId(a);
	}	
	//update
	@PutMapping(value="/getId1/{a}")
	public String putValue(@RequestBody MobileEntity m,@PathVariable Integer a) {
	return ms.putvalue(m,a);
	
}
	//change price value
	@PatchMapping(value="/getId2/{a}")
	public String putVal(@RequestBody MobileEntity m,@PathVariable Integer a) {
		return ms.putval(m,a);
	
	}
	@DeleteMapping(value="/delete/{a}")
	public String delete(@RequestBody MobileEntity m,@PathVariable Integer a) {
		return ms.delete(m,a);
	
	}
	
	@GetMapping(value= "/getmax")
	public MobileEntity getMax() {
		return ms.getMax();
		
	}

}
