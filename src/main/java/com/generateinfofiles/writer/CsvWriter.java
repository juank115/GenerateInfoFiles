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

/** Writes data to semicolon-delimited CSV files with headers. */
public class CsvWriter implements DataWriter {

    private static final String SEP      = ";";
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ISO_LOCAL_DATE;
    private final String outputDir;

    public CsvWriter(String outputDir) throws IOException {
        this.outputDir = outputDir;
        Files.createDirectories(Path.of(outputDir));
    }

    @Override
    public void writeProducts(List<Product> products) throws IOException {
        try (FileWriter fw = new FileWriter(outputDir + "/products.csv")) {
            fw.write("id" + SEP + "name" + SEP + "category" + SEP + "unit_price" + SEP + "stock\n");
            for (Product p : products) {
                fw.write(String.format("%s%s%s%s%s%s%.2f%s%d%n",
                        p.getId(), SEP, p.getName(), SEP, p.getCategory(),
                        SEP, p.getUnitPrice(), SEP, p.getStock()));
            }
        }
    }

    @Override
    public void writeSellers(List<Seller> sellers) throws IOException {
        try (FileWriter fw = new FileWriter(outputDir + "/sellers.csv")) {
            fw.write("id" + SEP + "first_name" + SEP + "last_name" + SEP +
                     "branch" + SEP + "email" + SEP + "phone\n");
            for (Seller s : sellers) {
                fw.write(String.format("%s%s%s%s%s%s%s%s%s%s%s%n",
                        s.getId(), SEP, s.getFirstName(), SEP, s.getLastName(), SEP,
                        s.getBranch(), SEP, s.getEmail(), SEP, s.getPhone()));
            }
        }
    }

    @Override
    public void writeSales(List<Sale> sales) throws IOException {
        try (FileWriter fw = new FileWriter(outputDir + "/sales.csv")) {
            fw.write("sale_id" + SEP + "seller_id" + SEP + "product_id" + SEP +
                     "quantity" + SEP + "unit_price" + SEP + "total" + SEP + "date\n");
            for (Sale s : sales) {
                fw.write(String.format("%s%s%s%s%s%s%d%s%.2f%s%.2f%s%s%n",
                        s.getSaleId(), SEP, s.getSellerId(), SEP, s.getProductId(), SEP,
                        s.getQuantity(), SEP, s.getUnitPrice(), SEP, s.getTotal(), SEP,
                        s.getDate().format(DATE_FMT)));
            }
        }
    }
}