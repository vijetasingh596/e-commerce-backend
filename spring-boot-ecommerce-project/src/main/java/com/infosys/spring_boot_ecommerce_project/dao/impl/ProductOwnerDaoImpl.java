package com.infosys.spring_boot_ecommerce_project.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.infosys.spring_boot_ecommerce_project.dao.ProductOwnerDao;
import com.infosys.spring_boot_ecommerce_project.entity.ProductOwner;
import com.infosys.spring_boot_ecommerce_project.repository.ProductOwnerRepository;

@Service
public class ProductOwnerDaoImpl implements ProductOwnerDao {

	@Autowired
	private ProductOwnerRepository ownerRepository;
	
	
	@Override
	public ProductOwner saveProductOwnerDao(ProductOwner owner) {
		// TODO Auto-generated method stub
		return ownerRepository.save(owner);
	}

	@Override
	public ProductOwner getProductOwnerByIdDao(int productOwnerId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ProductOwner getProductOwnerByEmailDao(String productOwnerEmail) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ProductOwner> getAllProductOwnerDao() {
		// TODO Auto-generated method stub
		return null;
	}

}
