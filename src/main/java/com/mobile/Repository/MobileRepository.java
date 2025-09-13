package com.mobile.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mobile.entity.MobileEntity;

public interface MobileRepository  extends JpaRepository<MobileEntity,Integer>{ 

}
