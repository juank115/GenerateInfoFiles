package com.generateinfofiles.generator;

import com.generateinfofiles.config.GeneratorConfig;
import com.generateinfofiles.model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Generates a list of Product objects with randomized attributes.
 */
public class ProductGenerator {

    private static final String[] CATEGORIES = {
        "Electronics", "Clothing", "Home", "Sports", "Food",
        "Toys", "Books", "Tools", "Cosmetics", "Automotive"
    };

    private static final String[] PREFIXES = {
        "Smart", "Pro", "Ultra", "Eco", "Max",
        "Mini", "Plus", "Basic", "Elite", "Premium"
    };

    private static final String[] SUFFIXES = {
        "X1", "V2", "3000", "Lite", "HD",
        "Turbo", "Neo", "Air", "Go", "S"
    };

    private final GeneratorConfig config;
    private final Random random;

    public ProductGenerator(GeneratorConfig config) {
        this.config = config;
        this.random = config.getSeed() != null ? new Random(config.getSeed()) : new Random();
    }

    /** Generates the configured number of products. */
    public List<Product> generate() {
        List<Product> products = new ArrayList<>(config.getNumProducts());
        for (int i = 1; i <= config.getNumProducts(); i++) {
            products.add(buildProduct(i));
        }
        return products;
    }

    private Product buildProduct(int index) {
        String id       = String.format("PROD_%03d", index);
        String category = CATEGORIES[random.nextInt(CATEGORIES.length)];
        String name     = PREFIXES[random.nextInt(PREFIXES.length)]
                          + " " + category
                          + " " + SUFFIXES[random.nextInt(SUFFIXES.length)];
        double price    = roundTwo(10.0 + (2999.99 - 10.0) * random.nextDouble());
        int    stock    = 5 + random.nextInt(496);

        if (config.isMessyData() && random.nextDouble() < config.getMessyRate()) {
            name  = applyMessiness(name);
            price = random.nextBoolean() ? 0.0 : price;
        }

        return new Product(id, name, category, price, stock);
    }

    private String applyMessiness(String value) {
        int type = random.nextInt(3);
        if (type == 0) return "";
        if (type == 1) return value.toUpperCase();
        return value + "  " + value.charAt(0);
    }

    private static double roundTwo(double v) {
        return Math.round(v * 100.0) / 100.0;
    }
}