package com.msn.real_estate_property_management.service;

import com.msn.real_estate_property_management.entity.PropertyEntity;
import com.msn.real_estate_property_management.repository.PropertyRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PropertyServiceImpl implements PropertyService {
    @Autowired
    PropertyRepo propertyRepo;
    @Override
    public PropertyEntity addProperty(PropertyEntity propertyEntity) {
        return propertyRepo.save(propertyEntity);
    }

    @Override
    public List<PropertyEntity> getAllProperties() {
        return propertyRepo.findAll();
    }

    @Override
    public PropertyEntity getPropertyById(Long propertyId) {
        return propertyRepo.findById(propertyId).get();
    }

    @Override
    public PropertyEntity updatePropertyById(PropertyEntity propertyEntity, Long propertyId) {
        PropertyEntity existingProperty = getPropertyById(propertyId);
        existingProperty.setPropertyTitle(propertyEntity.getPropertyTitle());
        existingProperty.setPropertyType(propertyEntity.getPropertyType());
        existingProperty.setLocation(propertyEntity.getLocation());
        existingProperty.setAreaInSqft(propertyEntity.getAreaInSqft());
        existingProperty.setBedroomCount(propertyEntity.getBedroomCount());
        existingProperty.setPrice(propertyEntity.getPrice());
        existingProperty.setOwnerName(propertyEntity.getOwnerName());
        existingProperty.setListingStatus(propertyEntity.getListingStatus());
        return propertyRepo.save(existingProperty);
    }


    @Override
    public void deletePropertyById(Long propertyId) {
        propertyRepo.deleteById(propertyId);
    }
}
