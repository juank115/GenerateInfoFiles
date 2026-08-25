package com.generateinfofiles.generator;

import com.generateinfofiles.config.GeneratorConfig;
import com.generateinfofiles.model.Sale;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SalesGeneratorTest {

    private static final LocalDate RANGE_START = LocalDate.of(2024, 1, 1);
    private static final LocalDate RANGE_END   = LocalDate.of(2025, 12, 31);

    private GeneratorConfig config(int sales) {
        return GeneratorConfig.builder().numProducts(10).numSellers(5).numSales(sales).build();
    }

    @Test
    void generateReturnsExactCount() {
        List<Sale> sales = new SalesGenerator(config(500)).generate();
        assertEquals(500, sales.size());
    }

    @Test
    void saleIdsAreUnique() {
        List<Sale> sales = new SalesGenerator(config(200)).generate();
        long distinct = sales.stream().map(Sale::getSaleId).distinct().count();
        assertEquals(200, distinct);
    }

    @Test
    void datesAreWithinRange() {
        List<Sale> sales = new SalesGenerator(config(300)).generate();
        for (Sale s : sales) {
            assertFalse(s.getDate().isBefore(RANGE_START),
                    "Date before range start: " + s.getDate());
            assertFalse(s.getDate().isAfter(RANGE_END),
                    "Date after range end: " + s.getDate());
        }
    }

    @Test
    void totalEqualsQuantityTimesUnitPrice() {
        GeneratorConfig c = GeneratorConfig.builder()
                .numProducts(10).numSellers(5).numSales(100).seed(7L).build();
        List<Sale> sales = new SalesGenerator(c).generate();
        for (Sale s : sales) {
            double expected = Math.round(s.getQuantity() * s.getUnitPrice() * 100.0) / 100.0;
            assertEquals(expected, s.getTotal(), 0.001,
                    "Total mismatch for sale " + s.getSaleId());
        }
    }

    @Test
    void sellerIdReferencesValidSeller() {
        GeneratorConfig c = GeneratorConfig.builder()
                .numProducts(10).numSellers(5).numSales(200).seed(3L).build();
        List<Sale> sales = new SalesGenerator(c).generate();
        for (Sale s : sales) {
            assertTrue(s.getSellerId().startsWith("SELL_"),
                    "Invalid seller reference: " + s.getSellerId());
        }
    }

    @Test
    void productIdReferencesValidProduct() {
        GeneratorConfig c = GeneratorConfig.builder()
                .numProducts(10).numSellers(5).numSales(200).seed(3L).build();
        List<Sale> sales = new SalesGenerator(c).generate();
        for (Sale s : sales) {
            assertTrue(s.getProductId().startsWith("PROD_"),
                    "Invalid product reference: " + s.getProductId());
        }
    }

    @Test
    void seedProducesReproducibleResults() {
        GeneratorConfig c1 = GeneratorConfig.builder().numProducts(5).numSellers(3).numSales(20).seed(55L).build();
        GeneratorConfig c2 = GeneratorConfig.builder().numProducts(5).numSellers(3).numSales(20).seed(55L).build();

        List<Sale> s1 = new SalesGenerator(c1).generate();
        List<Sale> s2 = new SalesGenerator(c2).generate();

        assertEquals(s1.size(), s2.size());
        for (int i = 0; i < s1.size(); i++) {
            assertEquals(s1.get(i).getSaleId(),   s2.get(i).getSaleId());
            assertEquals(s1.get(i).getSellerId(),  s2.get(i).getSellerId());
            assertEquals(s1.get(i).getProductId(), s2.get(i).getProductId());
            assertEquals(s1.get(i).getQuantity(),  s2.get(i).getQuantity());
            assertEquals(s1.get(i).getTotal(),     s2.get(i).getTotal(), 0.001);
        }
    }
}
