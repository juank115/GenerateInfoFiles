package com.generateinfofiles.config;

/**
 * Holds all configuration options for the data generator.
 * Supports a fluent builder pattern.
 */
public class GeneratorConfig {

    public enum Format { CSV, JSON, SQL }

    private final int numProducts;
    private final int numSellers;
    private final int numSales;
    private final Format format;
    private final String outputDir;
    private final Long seed;
    private final boolean messyData;
    private final double messyRate;

    private GeneratorConfig(Builder b) {
        this.numProducts = b.numProducts;
        this.numSellers  = b.numSellers;
        this.numSales    = b.numSales;
        this.format      = b.format;
        this.outputDir   = b.outputDir;
        this.seed        = b.seed;
        this.messyData   = b.messyData;
        this.messyRate   = b.messyRate;
    }

    public int     getNumProducts() { return numProducts; }
    public int     getNumSellers()  { return numSellers; }
    public int     getNumSales()    { return numSales; }
    public Format  getFormat()      { return format; }
    public String  getOutputDir()   { return outputDir; }
    public Long    getSeed()        { return seed; }
    public boolean isMessyData()    { return messyData; }
    public double  getMessyRate()   { return messyRate; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private int     numProducts = 100;
        private int     numSellers  = 50;
        private int     numSales    = 1000;
        private Format  format      = Format.CSV;
        private String  outputDir   = ".";
        private Long    seed        = null;
        private boolean messyData   = false;
        private double  messyRate   = 0.05;

        public Builder numProducts(int v)   { this.numProducts = v; return this; }
        public Builder numSellers(int v)    { this.numSellers  = v; return this; }
        public Builder numSales(int v)      { this.numSales    = v; return this; }
        public Builder format(Format v)     { this.format      = v; return this; }
        public Builder outputDir(String v)  { this.outputDir   = v; return this; }
        public Builder seed(Long v)         { this.seed        = v; return this; }
        public Builder messyData(boolean v) { this.messyData   = v; return this; }
        public Builder messyRate(double v)  { this.messyRate   = v; return this; }

        public GeneratorConfig build() {
            if (numProducts <= 0) throw new IllegalArgumentException("numProducts must be > 0");
            if (numSellers  <= 0) throw new IllegalArgumentException("numSellers must be > 0");
            if (numSales    <= 0) throw new IllegalArgumentException("numSales must be > 0");
            if (messyRate < 0 || messyRate > 1) throw new IllegalArgumentException("messyRate must be 0.0-1.0");
            return new GeneratorConfig(this);
        }
    }
}