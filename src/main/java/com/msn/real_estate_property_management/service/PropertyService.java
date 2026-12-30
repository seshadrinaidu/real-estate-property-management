package com.msn.real_estate_property_management.service;

import com.msn.real_estate_property_management.entity.PropertyEntity;

import java.util.List;

public interface PropertyService {
    // Create / list a new property
    PropertyEntity addProperty(PropertyEntity propertyEntity);

    // Get all property listings
    List<PropertyEntity> getAllProperties();

    // Get a single property by propertyId
    PropertyEntity getPropertyById(Long propertyId);

    // Update property details by propertyId
    PropertyEntity updatePropertyById(PropertyEntity propertyEntity, Long propertyId);

    // Delete a property listing by propertyId
    void deletePropertyById(Long propertyId);
}
