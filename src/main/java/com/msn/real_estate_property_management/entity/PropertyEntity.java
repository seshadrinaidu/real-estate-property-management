package com.msn.real_estate_property_management.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name ="properties" )
@Setter
@Getter
public class PropertyEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long propertyId;
    private String propertyTitle;
    private String propertyType;
    private String location;
    private Double areaInSqft;
    private Integer bedroomCount;
    private BigDecimal price;
    private String ownerName;
    private String listingStatus;
}
