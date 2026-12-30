package com.msn.real_estate_property_management.controller;

import com.msn.real_estate_property_management.entity.PropertyEntity;
import com.msn.real_estate_property_management.service.PropertyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
// Base : http://localhost:8431/property
@RequestMapping("/property")
public class PropertyController {

    @Autowired
    PropertyService propertyService;

    // POST : http://localhost:8431/property
    @PostMapping
    PropertyEntity addProperty(@RequestBody PropertyEntity propertyEntity) {
        return propertyService.addProperty(propertyEntity);
    }

    // GET : http://localhost:8431/property
    @GetMapping
    List<PropertyEntity> getAllProperties() {
        return propertyService.getAllProperties();
    }

    // GET : http://localhost:8431/property/getPropertyById/{id}
    @GetMapping("/getPropertyById/{id}")
    PropertyEntity getPropertyById(@PathVariable("id") Long propertyId) {
        return propertyService.getPropertyById(propertyId);
    }

    // PUT : http://localhost:8431/property/updatePropertyById/{id}
    @PutMapping("/updatePropertyById/{id}")
    PropertyEntity updatePropertyById(@PathVariable("id") Long propertyId, @RequestBody PropertyEntity propertyEntity) {
        return propertyService.updatePropertyById(propertyEntity, propertyId);
    }

    // DELETE : http://localhost:8431/property/deletePropertyById/{id}
    @DeleteMapping("/deletePropertyById/{id}")
    String deletePropertyById(@PathVariable("id") Long propertyId) {
        propertyService.deletePropertyById(propertyId);
        return "Property With Id " + propertyId + " has removed";
    }
}
