package com.generateinfofiles;

import com.generateinfofiles.config.GeneratorConfig;
import com.generateinfofiles.generator.ProductGenerator;
import com.generateinfofiles.generator.SalesGenerator;
import com.generateinfofiles.generator.SellerGenerator;
import com.generateinfofiles.model.Product;
import com.generateinfofiles.model.Sale;
import com.generateinfofiles.model.Seller;
import com.generateinfofiles.writer.CsvWriter;
import com.generateinfofiles.writer.DataWriter;
import com.generateinfofiles.writer.JsonWriter;
import com.generateinfofiles.writer.SqlWriter;

import java.io.IOException;
import java.util.List;

/**
 * Entry point for the GenerateInfoFiles application.
 *
 * <p>Usage:
 * <pre>
 *   java -jar GenerateInfoFiles.jar [options]
 *
 *   Options:
 *     --products  &lt;n&gt;    Number of products (default: 100)
 *     --sellers   &lt;n&gt;    Number of sellers  (default: 50)
 *     --sales     &lt;n&gt;    Number of sales    (default: 1000)
 *     --format    &lt;fmt&gt;  Output format: CSV | JSON | SQL (default: CSV)
 *     --output    &lt;dir&gt;  Output directory (default: current directory)
 *     --seed      &lt;n&gt;    Random seed for reproducibility (optional)
 *     --messy             Enable messy / dirty data injection
 *     --messy-rate &lt;r&gt;   Fraction of records to corrupt, 0.0-1.0 (default: 0.05)
 *     --help              Show this help message
 * </pre>
 */
public class GenerateInfoFiles {

    public static void main(String[] args) {
        GeneratorConfig config;
        try {
            config = parseArgs(args);
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
            printHelp();
            System.exit(1);
            return;
        }

        System.out.println("=== GenerateInfoFiles v2.0 ===");
        System.out.printf("Format : %s%n", config.getFormat());
        System.out.printf("Output : %s%n", config.getOutputDir());
        System.out.printf("Products : %d | Sellers : %d | Sales : %d%n",
                config.getNumProducts(), config.getNumSellers(), config.getNumSales());
        if (config.getSeed() != null)  System.out.printf("Seed   : %d%n", config.getSeed());
        if (config.isMessyData())      System.out.printf("Messy  : %.0f%%%n", config.getMessyRate() * 100);
        System.out.println();

        long start = System.currentTimeMillis();

        // --- Generate data ---
        List<Product> products = new ProductGenerator(config).generate();
        List<Seller>  sellers  = new SellerGenerator(config).generate();
        List<Sale>    sales    = new SalesGenerator(config).generate();

        // --- Write data ---
        try {
            DataWriter writer = createWriter(config);
            writer.writeProducts(products);
            writer.writeSellers(sellers);
            writer.writeSales(sales);
        } catch (IOException e) {
            System.err.println("I/O error while writing files: " + e.getMessage());
            System.exit(2);
        }

        long elapsed = System.currentTimeMillis() - start;
        System.out.printf("Done! Generated %d products, %d sellers, %d sales in %d ms.%n",
                products.size(), sellers.size(), sales.size(), elapsed);
        System.out.printf("Files written to: %s%n", config.getOutputDir());
    }

    // -------------------------------------------------------------------------
    //  Argument parsing
    // -------------------------------------------------------------------------

    private static GeneratorConfig parseArgs(String[] args) {
        GeneratorConfig.Builder builder = GeneratorConfig.builder();

        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "--products"   -> builder.numProducts(parseInt(args, i++, "--products"));
                case "--sellers"    -> builder.numSellers(parseInt(args, i++, "--sellers"));
                case "--sales"      -> builder.numSales(parseInt(args, i++, "--sales"));
                case "--format"     -> builder.format(parseFormat(args, i++));
                case "--output"     -> builder.outputDir(nextArg(args, i++, "--output"));
                case "--seed"       -> builder.seed(parseLong(args, i++, "--seed"));
                case "--messy"      -> builder.messyData(true);
                case "--messy-rate" -> builder.messyRate(parseDouble(args, i++, "--messy-rate"));
                case "--help"       -> { printHelp(); System.exit(0); }
                default -> throw new IllegalArgumentException("Unknown option: " + args[i]);
            }
        }
        return builder.build();
    }

    private static String nextArg(String[] args, int flagIdx, String flag) {
        int valIdx = flagIdx + 1;
        if (valIdx >= args.length) throw new IllegalArgumentException(flag + " requires a value");
        return args[valIdx];
    }

    private static int parseInt(String[] args, int flagIdx, String flag) {
        try { return Integer.parseInt(nextArg(args, flagIdx, flag)); }
        catch (NumberFormatException e) {
            throw new IllegalArgumentException(flag + " requires an integer value");
        }
    }

    private static long parseLong(String[] args, int flagIdx, String flag) {
        try { return Long.parseLong(nextArg(args, flagIdx, flag)); }
        catch (NumberFormatException e) {
            throw new IllegalArgumentException(flag + " requires a long integer value");
        }
    }

    private static double parseDouble(String[] args, int flagIdx, String flag) {
        try { return Double.parseDouble(nextArg(args, flagIdx, flag)); }
        catch (NumberFormatException e) {
            throw new IllegalArgumentException(flag + " requires a decimal value");
        }
    }

    private static GeneratorConfig.Format parseFormat(String[] args, int flagIdx) {
        String val = nextArg(args, flagIdx, "--format").toUpperCase();
        try { return GeneratorConfig.Format.valueOf(val); }
        catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("--format must be one of: CSV, JSON, SQL (got: " + val + ")");
        }
    }

    // -------------------------------------------------------------------------
    //  Writer factory
    // -------------------------------------------------------------------------

    private static DataWriter createWriter(GeneratorConfig config) throws IOException {
        return switch (config.getFormat()) {
            case CSV  -> new CsvWriter(config.getOutputDir());
            case JSON -> new JsonWriter(config.getOutputDir());
            case SQL  -> new SqlWriter(config.getOutputDir());
        };
    }

    // -------------------------------------------------------------------------
    //  Help
    // -------------------------------------------------------------------------

    private static void printHelp() {
        System.out.println("""
                Usage: java -jar GenerateInfoFiles.jar [options]

                Options:
                  --products  <n>    Number of products to generate (default: 100)
                  --sellers   <n>    Number of sellers  to generate (default: 50)
                  --sales     <n>    Number of sales    to generate (default: 1000)
                  --format    <fmt>  Output format: CSV | JSON | SQL  (default: CSV)
                  --output    <dir>  Output directory                 (default: .)
                  --seed      <n>    Fixed random seed for reproducibility
                  --messy            Inject messy / dirty data
                  --messy-rate <r>   Fraction of records to corrupt [0.0-1.0] (default: 0.05)
                  --help             Show this help message

                Examples:
                  java -jar GenerateInfoFiles.jar
                  java -jar GenerateInfoFiles.jar --products 200 --sellers 80 --sales 5000
                  java -jar GenerateInfoFiles.jar --format JSON --output ./output --seed 42
                  java -jar GenerateInfoFiles.jar --format SQL  --messy --messy-rate 0.1
                """);
    }
}
