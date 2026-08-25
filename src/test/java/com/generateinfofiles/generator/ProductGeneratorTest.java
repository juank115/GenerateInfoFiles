package com.generateinfofiles.generator;

import com.generateinfofiles.config.GeneratorConfig;
import com.generateinfofiles.model.Product;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProductGeneratorTest {

    private GeneratorConfig config(int n) {
        return GeneratorConfig.builder().numProducts(n).numSellers(1).numSales(1).build();
    }

    @Test
    void generateReturnsExactCount() {
        List<Product> products = new ProductGenerator(config(50)).generate();
        assertEquals(50, products.size());
    }

    @Test
    void idsAreUnique() {
        List<Product> products = new ProductGenerator(config(100)).generate();
        long distinct = products.stream().map(Product::getId).distinct().count();
        assertEquals(100, distinct);
    }

    @Test
    void priceIsWithinRange() {
        List<Product> products = new ProductGenerator(config(200)).generate();
        for (Product p : products) {
            assertTrue(p.getUnitPrice() >= 0.0,
                    "Price must be non-negative, got " + p.getUnitPrice());
            assertTrue(p.getUnitPrice() <= 3000.0,
                    "Price must be <= 3000, got " + p.getUnitPrice());
        }
    }

    @Test
    void stockIsWithinRange() {
        List<Product> products = new ProductGenerator(config(200)).generate();
        for (Product p : products) {
            assertTrue(p.getStock() >= 5 && p.getStock() <= 500,
                    "Stock out of range: " + p.getStock());
        }
    }

    @Test
    void seedProducesReproducibleResults() {
        GeneratorConfig c1 = GeneratorConfig.builder().numProducts(20).numSellers(1).numSales(1).seed(42L).build();
        GeneratorConfig c2 = GeneratorConfig.builder().numProducts(20).numSellers(1).numSales(1).seed(42L).build();

        List<Product> p1 = new ProductGenerator(c1).generate();
        List<Product> p2 = new ProductGenerator(c2).generate();

        assertEquals(p1.size(), p2.size());
        for (int i = 0; i < p1.size(); i++) {
            assertEquals(p1.get(i).getId(),       p2.get(i).getId());
            assertEquals(p1.get(i).getName(),     p2.get(i).getName());
            assertEquals(p1.get(i).getCategory(), p2.get(i).getCategory());
            assertEquals(p1.get(i).getUnitPrice(),p2.get(i).getUnitPrice());
            assertEquals(p1.get(i).getStock(),    p2.get(i).getStock());
        }
    }

    @Test
    void categoryIsNeverNull() {
        List<Product> products = new ProductGenerator(config(50)).generate();
        products.forEach(p -> assertNotNull(p.getCategory()));
    }
}
