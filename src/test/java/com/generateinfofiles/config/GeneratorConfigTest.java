package com.generateinfofiles.config;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GeneratorConfigTest {

    @Test
    void defaultValuesAreCorrect() {
        GeneratorConfig c = GeneratorConfig.builder().build();
        assertEquals(100, c.getNumProducts());
        assertEquals(50,  c.getNumSellers());
        assertEquals(1000, c.getNumSales());
        assertEquals(GeneratorConfig.Format.CSV, c.getFormat());
        assertEquals(".", c.getOutputDir());
        assertNull(c.getSeed());
        assertFalse(c.isMessyData());
        assertEquals(0.05, c.getMessyRate(), 0.001);
    }

    @Test
    void builderOverridesAllFields() {
        GeneratorConfig c = GeneratorConfig.builder()
                .numProducts(200)
                .numSellers(80)
                .numSales(5000)
                .format(GeneratorConfig.Format.JSON)
                .outputDir("/tmp/out")
                .seed(42L)
                .messyData(true)
                .messyRate(0.15)
                .build();

        assertEquals(200, c.getNumProducts());
        assertEquals(80,  c.getNumSellers());
        assertEquals(5000, c.getNumSales());
        assertEquals(GeneratorConfig.Format.JSON, c.getFormat());
        assertEquals("/tmp/out", c.getOutputDir());
        assertEquals(42L, c.getSeed());
        assertTrue(c.isMessyData());
        assertEquals(0.15, c.getMessyRate(), 0.001);
    }

    @Test
    void buildThrowsOnZeroProducts() {
        assertThrows(IllegalArgumentException.class, () ->
                GeneratorConfig.builder().numProducts(0).build());
    }

    @Test
    void buildThrowsOnNegativeSellers() {
        assertThrows(IllegalArgumentException.class, () ->
                GeneratorConfig.builder().numSellers(-1).build());
    }

    @Test
    void buildThrowsOnZeroSales() {
        assertThrows(IllegalArgumentException.class, () ->
                GeneratorConfig.builder().numSales(0).build());
    }

    @Test
    void buildThrowsOnMessyRateOutOfRange() {
        assertThrows(IllegalArgumentException.class, () ->
                GeneratorConfig.builder().messyRate(1.5).build());
        assertThrows(IllegalArgumentException.class, () ->
                GeneratorConfig.builder().messyRate(-0.01).build());
    }

    @Test
    void allFormatsAreAvailable() {
        for (GeneratorConfig.Format fmt : GeneratorConfig.Format.values()) {
            GeneratorConfig c = GeneratorConfig.builder().format(fmt).build();
            assertEquals(fmt, c.getFormat());
        }
    }
}
