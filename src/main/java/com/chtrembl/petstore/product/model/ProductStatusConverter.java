package com.chtrembl.petstore.product.model;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = false)
public class ProductStatusConverter implements AttributeConverter<Product.Status, String> {

    @Override
    public String convertToDatabaseColumn(Product.Status status) {
        return status == null ? null : status.getValue();
    }

    @Override
    public Product.Status convertToEntityAttribute(String dbValue) {
        return dbValue == null ? null : Product.Status.fromValue(dbValue);
    }
}
