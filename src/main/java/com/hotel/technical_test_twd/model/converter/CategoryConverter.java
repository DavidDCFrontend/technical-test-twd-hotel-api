package com.hotel.technical_test_twd.model.converter;

import com.hotel.technical_test_twd.model.enums.Category;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.Arrays;

@Converter(autoApply = true)
public class CategoryConverter implements AttributeConverter<Category, Integer> {

    @Override
    public Integer convertToDatabaseColumn(Category category) {
        if (category == null) return null;
        return category.getValue();
    }

    @Override
    public Category convertToEntityAttribute(Integer dbData) {
        if (dbData == null) return null;
        return Arrays.stream(Category.values())
                .filter(c -> c.getValue() == dbData)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Valor desconocido: " + dbData));
    }
}

