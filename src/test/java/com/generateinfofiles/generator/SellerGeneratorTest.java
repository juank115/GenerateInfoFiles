package com.generateinfofiles.generator;

import com.generateinfofiles.config.GeneratorConfig;
import com.generateinfofiles.model.Seller;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SellerGeneratorTest {

    private GeneratorConfig config(int n) {
        return GeneratorConfig.builder().numProducts(1).numSellers(n).numSales(1).build();
    }

    @Test
    void generateReturnsExactCount() {
        List<Seller> sellers = new SellerGenerator(config(30)).generate();
        assertEquals(30, sellers.size());
    }

    @Test
    void idsAreUnique() {
        List<Seller> sellers = new SellerGenerator(config(50)).generate();
        long distinct = sellers.stream().map(Seller::getId).distinct().count();
        assertEquals(50, distinct);
    }

    @Test
    void emailContainsAtSign() {
        List<Seller> sellers = new SellerGenerator(config(50)).generate();
        for (Seller s : sellers) {
            // In normal mode every email should contain '@'
            if (!s.getEmail().equals("N/A")) {
                assertTrue(s.getEmail().contains("@"),
                        "Expected '@' in email: " + s.getEmail());
            }
        }
    }

    @Test
    void phoneMatchesFormat() {
        GeneratorConfig c = GeneratorConfig.builder().numProducts(1).numSellers(50).numSales(1).seed(1L).build();
        List<Seller> sellers = new SellerGenerator(c).generate();
        for (Seller s : sellers) {
            assertTrue(s.getPhone().matches("\\+1-\\d{3}-\\d{3}-\\d{4}"),
                    "Phone format invalid: " + s.getPhone());
        }
    }

    @Test
    void seedProducesReproducibleResults() {
        GeneratorConfig c1 = GeneratorConfig.builder().numProducts(1).numSellers(10).numSales(1).seed(99L).build();
        GeneratorConfig c2 = GeneratorConfig.builder().numProducts(1).numSellers(10).numSales(1).seed(99L).build();

        List<Seller> s1 = new SellerGenerator(c1).generate();
        List<Seller> s2 = new SellerGenerator(c2).generate();

        assertEquals(s1.size(), s2.size());
        for (int i = 0; i < s1.size(); i++) {
            assertEquals(s1.get(i).getId(),        s2.get(i).getId());
            assertEquals(s1.get(i).getFirstName(), s2.get(i).getFirstName());
            assertEquals(s1.get(i).getLastName(),  s2.get(i).getLastName());
            assertEquals(s1.get(i).getBranch(),    s2.get(i).getBranch());
        }
    }
}
