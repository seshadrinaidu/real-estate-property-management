package com.msn.real_estate_property_management.repository;

import com.msn.real_estate_property_management.entity.PropertyEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PropertyRepo extends JpaRepository<PropertyEntity,Long> {
}
