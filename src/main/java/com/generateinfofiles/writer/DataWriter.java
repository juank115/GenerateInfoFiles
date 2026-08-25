package com.generateinfofiles.writer;

import com.generateinfofiles.model.Product;
import com.generateinfofiles.model.Sale;
import com.generateinfofiles.model.Seller;

import java.io.IOException;
import java.util.List;

/** Common interface for all data writers (CSV, JSON, SQL). */
public interface DataWriter {
    void writeProducts(List<Product> products) throws IOException;
    void writeSellers(List<Seller> sellers)    throws IOException;
    void writeSales(List<Sale> sales)          throws IOException;
}