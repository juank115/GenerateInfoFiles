# GenerateInfoFiles

A Java utility that generates simulated CSV data files for a sales system.
Useful for testing, demos, and data analysis exercises.

---

## Generated Files

| File | Description |
|---|---|
| `products.csv` | Product catalog with category, unit price, and stock |
| `sellers.csv` | Seller list with branch, email, and phone number |
| `sales.csv` | Sales transactions with ID, calculated total, and date |

### Column Structure

**products.csv**
```
id;name;category;unit_price;stock
```

**sellers.csv**
```
id;first_name;last_name;branch;email;phone
```

**sales.csv**
```
sale_id;seller_id;product_id;quantity;unit_price;total;date
```

---

## How to Build and Run

### Build (Maven)

```bash
mvn clean package
```

This produces `target/GenerateInfoFiles-2.0.0-jar-with-dependencies.jar` — a self-contained executable JAR.

### Run

```bash
# Default: 100 products, 50 sellers, 1000 sales → CSV in current directory
java -jar target/GenerateInfoFiles-2.0.0-jar-with-dependencies.jar

# Custom counts
java -jar target/GenerateInfoFiles-2.0.0-jar-with-dependencies.jar --products 200 --sellers 80 --sales 5000

# JSON output with fixed seed (reproducible)
java -jar target/GenerateInfoFiles-2.0.0-jar-with-dependencies.jar --format JSON --output ./output --seed 42

# SQL output with messy/dirty data (20% of records corrupted)
java -jar target/GenerateInfoFiles-2.0.0-jar-with-dependencies.jar --format SQL --messy --messy-rate 0.2
```

### CLI Options

| Option | Default | Description |
|---|---|---|
| `--products <n>` | 100 | Number of products |
| `--sellers <n>` | 50 | Number of sellers |
| `--sales <n>` | 1000 | Number of sales |
| `--format <fmt>` | CSV | Output format: `CSV` \| `JSON` \| `SQL` |
| `--output <dir>` | `.` | Output directory |
| `--seed <n>` | *(random)* | Fixed random seed for reproducibility |
| `--messy` | *(off)* | Enable messy / dirty data injection |
| `--messy-rate <r>` | 0.05 | Fraction of records to corrupt (0.0–1.0) |
| `--help` | | Show help message |

---

## What is Generated

- **Products** — Random names built from prefix + category + suffix combinations, with a random price (10.00 – 2999.99) and stock level (5 – 500).
- **Sellers** — Random first and last name combinations, assigned to a branch, with a generated email and phone number.
- **Sales** — Each record links a seller to a product, includes a random quantity (1–20), a random unit price, the calculated total, and a random date between 2024-01-01 and 2025-12-31.

---

## Running Tests

```bash
mvn test
```

32 unit tests across 5 test classes covering generators, writers, config validation, and reproducibility.

---

## Changelog

### v2.0
- Added headers to all CSV files
- Changed delimiter from `|` to `;` (Excel / LibreOffice compatible)
- New columns: `category`, `stock`, `email`, `phone`, `sale_id`, `unit_price`, `total`
- Extended date range: 2024-01-01 to 2025-12-31
- JSON and SQL output formats added
- Fluent builder pattern for `GeneratorConfig`
- Named CLI flags (`--products`, `--format`, `--seed`, `--messy`, …)
- Messy/dirty data injection support
- Reproducible output via seed
- 32 JUnit 5 unit tests
- Maven project structure
- Improved console output with execution time
- Larger variety of names, branches, categories, and product names
- All variables, constants, and documentation written in English

### v1.0
- Initial release: basic CSV generation for products, sellers, and sales

---

## Requirements

- Java 26 or higher
- Maven 3.6+ (for building)

---

## License

MIT
