package com.epam.rd.autocode.assessment.appliances.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.epam.rd.autocode.assessment.appliances.model.Orders;

import jakarta.transaction.Transactional;

@Repository
public interface OrdersRepository extends JpaRepository<Orders, Long>{
	List<Orders> findByClientId(Long clientId);
//	@Transactional
//	default Orders updateOrInsert(Orders entity) {
//		return save(entity);
//	};
}
