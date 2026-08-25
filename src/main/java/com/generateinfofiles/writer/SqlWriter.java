package com.generateinfofiles.writer;

import com.generateinfofiles.model.Product;
import com.generateinfofiles.model.Sale;
import com.generateinfofiles.model.Seller;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.format.DateTimeFormatter;
import java.util.List;

/** Writes data as ANSI SQL INSERT statements compatible with MySQL, PostgreSQL, and SQLite. */
public class SqlWriter implements DataWriter {

    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ISO_LOCAL_DATE;
    private final String outputDir;

    public SqlWriter(String outputDir) throws IOException {
        this.outputDir = outputDir;
        Files.createDirectories(Path.of(outputDir));
    }

    @Override
    public void writeProducts(List<Product> products) throws IOException {
        try (FileWriter fw = new FileWriter(outputDir + "/products.sql")) {
            fw.write("-- Products table\n");
            fw.write("CREATE TABLE IF NOT EXISTS products (\n");
            fw.write("  id           VARCHAR(10)    PRIMARY KEY,\n");
            fw.write("  name         VARCHAR(100)   NOT NULL,\n");
            fw.write("  category     VARCHAR(50)    NOT NULL,\n");
            fw.write("  unit_price   DECIMAL(10,2)  NOT NULL,\n");
            fw.write("  stock        INT            NOT NULL\n");
            fw.write(");\n\n");
            for (Product p : products) {
                fw.write(String.format(
                    "INSERT INTO products VALUES ('%s', '%s', '%s', %.2f, %d);%n",
                    sql(p.getId()), sql(p.getName()), sql(p.getCategory()),
                    p.getUnitPrice(), p.getStock()));
            }
        }
    }

    @Override
    public void writeSellers(List<Seller> sellers) throws IOException {
        try (FileWriter fw = new FileWriter(outputDir + "/sellers.sql")) {
            fw.write("-- Sellers table\n");
            fw.write("CREATE TABLE IF NOT EXISTS sellers (\n");
            fw.write("  id           VARCHAR(10)    PRIMARY KEY,\n");
            fw.write("  first_name   VARCHAR(50)    NOT NULL,\n");
            fw.write("  last_name    VARCHAR(50)    NOT NULL,\n");
            fw.write("  branch       VARCHAR(50)    NOT NULL,\n");
            fw.write("  email        VARCHAR(100),\n");
            fw.write("  phone        VARCHAR(20)\n");
            fw.write(");\n\n");
            for (Seller s : sellers) {
                fw.write(String.format(
                    "INSERT INTO sellers VALUES ('%s', '%s', '%s', '%s', '%s', '%s');%n",
                    sql(s.getId()), sql(s.getFirstName()), sql(s.getLastName()),
                    sql(s.getBranch()), sql(s.getEmail()), sql(s.getPhone())));
            }
        }
    }

    @Override
    public void writeSales(List<Sale> sales) throws IOException {
        try (FileWriter fw = new FileWriter(outputDir + "/sales.sql")) {
            fw.write("-- Sales table\n");
            fw.write("CREATE TABLE IF NOT EXISTS sales (\n");
            fw.write("  sale_id      VARCHAR(12)    PRIMARY KEY,\n");
            fw.write("  seller_id    VARCHAR(10),\n");
            fw.write("  product_id   VARCHAR(10),\n");
            fw.write("  quantity     INT            NOT NULL,\n");
            fw.write("  unit_price   DECIMAL(10,2)  NOT NULL,\n");
            fw.write("  total        DECIMAL(12,2)  NOT NULL,\n");
            fw.write("  date         DATE           NOT NULL\n");
            fw.write(");\n\n");
            for (Sale s : sales) {
                fw.write(String.format(
                    "INSERT INTO sales VALUES ('%s', '%s', '%s', %d, %.2f, %.2f, '%s');%n",
                    sql(s.getSaleId()), sql(s.getSellerId()), sql(s.getProductId()),
                    s.getQuantity(), s.getUnitPrice(), s.getTotal(),
                    s.getDate().format(DATE_FMT)));
            }
        }
    }

    private static String sql(String v) {
        if (v == null) return "";
        return v.replace("'", "''");
    }
}