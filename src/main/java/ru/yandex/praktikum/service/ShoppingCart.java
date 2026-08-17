package ru.yandex.praktikum.service;

import ru.yandex.praktikum.model.Food;
import ru.yandex.praktikum.model.Discountable;

public class ShoppingCart {
    private Food[] items;

    public ShoppingCart(Food[] items) {
        this.items = items;
    }

    public double getTotalPriceWithoutDiscount() {
        double total = 0;
        for (Food item : items) {
            if (item != null) {
                total += item.getTotalPrice();
            }
        }
        return total;
    }

    public double getTotalPriceWithDiscount() {
        double total = 0;
        for (Food item : items) {
            if (item != null) {
                double price = item.getTotalPrice();
                double discount = 0;
                if (item instanceof Discountable) {
                    discount = ((Discountable) item).getDiscount();
                }
                total += price * (1 - discount / 100);
            }
        }
        return total;
    }

    public double getTotalVegetarianPriceWithoutDiscount() {
        double total = 0;
        for (Food item : items) {
            if (item != null && item.isVegetarian()) {
                total += item.getTotalPrice();
            }
        }
        return total;
    }
}