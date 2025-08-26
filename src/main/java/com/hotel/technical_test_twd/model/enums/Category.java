package com.hotel.technical_test_twd.model.enums;

public enum Category {
    ONE_STAR(1),
    TWO_STAR(2),
    THREE_STAR(3),
    FOUR_STAR(4),
    FIVE_STAR(5);

    private final int value;

    Category(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static Category fromValor(int valor){
        for (Category categoria : values()) {
            if (categoria.value == valor) {
                return categoria;
            }
        }
        throw new IllegalArgumentException("Categoría no válida: " + valor);
    }
}
