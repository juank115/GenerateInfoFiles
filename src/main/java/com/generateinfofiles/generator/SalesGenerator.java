package com.generateinfofiles.generator;

import com.generateinfofiles.config.GeneratorConfig;
import com.generateinfofiles.model.Sale;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Generates a list of Sale objects referencing existing product and seller IDs.
 */
public class SalesGenerator {

    private static final LocalDate START_DATE = LocalDate.of(2024, 1, 1);
    private static final LocalDate END_DATE   = LocalDate.of(2025, 12, 31);

    private final GeneratorConfig config;
    private final Random random;

    public SalesGenerator(GeneratorConfig config) {
        this.config = config;
        this.random = config.getSeed() != null ? new Random(config.getSeed() + 2) : new Random();
    }

    /** Generates sales records referencing the configured product and seller counts. */
    public List<Sale> generate() {
        long totalDays = ChronoUnit.DAYS.between(START_DATE, END_DATE);
        List<Sale> sales = new ArrayList<>(config.getNumSales());

        for (int i = 1; i <= config.getNumSales(); i++) {
            String sellerId  = String.format("SELL_%03d", 1 + random.nextInt(config.getNumSellers()));
            String productId = String.format("PROD_%03d", 1 + random.nextInt(config.getNumProducts()));
            int    quantity  = 1 + random.nextInt(20);
            double unitPrice = roundTwo(10.0 + (2999.99 - 10.0) * random.nextDouble());
            double total     = roundTwo(quantity * unitPrice);
            LocalDate date   = START_DATE.plusDays(random.nextInt((int) totalDays));

            if (config.isMessyData() && random.nextDouble() < config.getMessyRate()) {
                sellerId = random.nextBoolean() ? "" : sellerId;
                quantity = random.nextBoolean() ? -1 : quantity;
            }

            sales.add(new Sale(
                    String.format("SALE_%06d", i),
                    sellerId, productId, quantity, unitPrice, total, date
            ));
        }
        return sales;
    }

    private static double roundTwo(double v) {
        return Math.round(v * 100.0) / 100.0;
    }
}