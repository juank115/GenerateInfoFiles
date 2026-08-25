package com.generateinfofiles.writer;

import com.generateinfofiles.model.Product;
import com.generateinfofiles.model.Sale;
import com.generateinfofiles.model.Seller;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CsvWriterTest {

    @TempDir
    Path tempDir;

    private List<Product> sampleProducts() {
        return List.of(
                new Product("PROD_001", "Smart Electronics X1", "Electronics", 299.99, 50),
                new Product("PROD_002", "Eco Home Lite",        "Home",        49.99,  200)
        );
    }

    private List<Seller> sampleSellers() {
        return List.of(
                new Seller("SELL_001", "Carlos", "Garcia", "North", "carlos.garcia1@company.com", "+1-555-123-4567"),
                new Seller("SELL_002", "Ana",    "Lopez",  "South", "ana.lopez2@sales.net",       "+1-555-987-6543")
        );
    }

    private List<Sale> sampleSales() {
        return List.of(
                new Sale("SALE_000001", "SELL_001", "PROD_001", 3, 299.99, 899.97, LocalDate.of(2024, 3, 15)),
                new Sale("SALE_000002", "SELL_002", "PROD_002", 5,  49.99, 249.95, LocalDate.of(2025, 7,  1))
        );
    }

    @Test
    void productsFileIsCreated() throws IOException {
        new CsvWriter(tempDir.toString()).writeProducts(sampleProducts());
        assertTrue(Files.exists(tempDir.resolve("products.csv")));
    }

    @Test
    void productsFileHasHeader() throws IOException {
        new CsvWriter(tempDir.toString()).writeProducts(sampleProducts());
        String firstLine = Files.readAllLines(tempDir.resolve("products.csv")).get(0);
        assertEquals("id;name;category;unit_price;stock", firstLine);
    }

    @Test
    void productsFileHasCorrectRowCount() throws IOException {
        new CsvWriter(tempDir.toString()).writeProducts(sampleProducts());
        long lines = Files.lines(tempDir.resolve("products.csv")).count();
        assertEquals(3, lines); // 1 header + 2 data rows
    }

    @Test
    void sellersFileHasHeader() throws IOException {
        new CsvWriter(tempDir.toString()).writeSellers(sampleSellers());
        String firstLine = Files.readAllLines(tempDir.resolve("sellers.csv")).get(0);
        assertEquals("id;first_name;last_name;branch;email;phone", firstLine);
    }

    @Test
    void salesFileHasHeader() throws IOException {
        new CsvWriter(tempDir.toString()).writeSales(sampleSales());
        String firstLine = Files.readAllLines(tempDir.resolve("sales.csv")).get(0);
        assertEquals("sale_id;seller_id;product_id;quantity;unit_price;total;date", firstLine);
    }

    @Test
    void salesRowContainsExpectedDate() throws IOException {
        new CsvWriter(tempDir.toString()).writeSales(sampleSales());
        List<String> lines = Files.readAllLines(tempDir.resolve("sales.csv"));
        assertTrue(lines.get(1).contains("2024-03-15"), "Expected date in first data row");
    }

    @Test
    void productsRowContainsExpectedId() throws IOException {
        new CsvWriter(tempDir.toString()).writeProducts(sampleProducts());
        List<String> lines = Files.readAllLines(tempDir.resolve("products.csv"));
        assertTrue(lines.get(1).startsWith("PROD_001;"));
    }
}
