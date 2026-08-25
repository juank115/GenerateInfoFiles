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

/** Writes data to formatted JSON files without any external dependencies. */
public class JsonWriter implements DataWriter {

    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ISO_LOCAL_DATE;
    private final String outputDir;

    public JsonWriter(String outputDir) throws IOException {
        this.outputDir = outputDir;
        Files.createDirectories(Path.of(outputDir));
    }

    @Override
    public void writeProducts(List<Product> products) throws IOException {
        try (FileWriter fw = new FileWriter(outputDir + "/products.json")) {
            fw.write("{\n  \"products\": [\n");
            for (int i = 0; i < products.size(); i++) {
                Product p = products.get(i);
                fw.write(String.format(
                    "    {\"id\": \"%s\", \"name\": \"%s\", \"category\": \"%s\", \"unit_price\": %.2f, \"stock\": %d}%s%n",
                    p.getId(), esc(p.getName()), esc(p.getCategory()),
                    p.getUnitPrice(), p.getStock(),
                    i < products.size() - 1 ? "," : ""));
            }
            fw.write("  ]\n}\n");
        }
    }

    @Override
    public void writeSellers(List<Seller> sellers) throws IOException {
        try (FileWriter fw = new FileWriter(outputDir + "/sellers.json")) {
            fw.write("{\n  \"sellers\": [\n");
            for (int i = 0; i < sellers.size(); i++) {
                Seller s = sellers.get(i);
                fw.write(String.format(
                    "    {\"id\": \"%s\", \"first_name\": \"%s\", \"last_name\": \"%s\", \"branch\": \"%s\", \"email\": \"%s\", \"phone\": \"%s\"}%s%n",
                    s.getId(), esc(s.getFirstName()), esc(s.getLastName()),
                    esc(s.getBranch()), esc(s.getEmail()), esc(s.getPhone()),
                    i < sellers.size() - 1 ? "," : ""));
            }
            fw.write("  ]\n}\n");
        }
    }

    @Override
    public void writeSales(List<Sale> sales) throws IOException {
        try (FileWriter fw = new FileWriter(outputDir + "/sales.json")) {
            fw.write("{\n  \"sales\": [\n");
            for (int i = 0; i < sales.size(); i++) {
                Sale s = sales.get(i);
                fw.write(String.format(
                    "    {\"sale_id\": \"%s\", \"seller_id\": \"%s\", \"product_id\": \"%s\", \"quantity\": %d, \"unit_price\": %.2f, \"total\": %.2f, \"date\": \"%s\"}%s%n",
                    s.getSaleId(), esc(s.getSellerId()), esc(s.getProductId()),
                    s.getQuantity(), s.getUnitPrice(), s.getTotal(),
                    s.getDate().format(DATE_FMT),
                    i < sales.size() - 1 ? "," : ""));
            }
            fw.write("  ]\n}\n");
        }
    }

    private static String esc(String v) {
        if (v == null) return "";
        return v.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}