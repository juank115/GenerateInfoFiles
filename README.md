# GenerateInfoFiles

> A Java utility that generates realistic simulated data files (CSV, JSON, SQL) for sales systems.  
> Useful for testing, demos, data-pipeline development, and data-analysis exercises.

![Java](https://img.shields.io/badge/Java-26-orange?logo=openjdk)
![Maven](https://img.shields.io/badge/Maven-3.6%2B-blue?logo=apachemaven)
![License](https://img.shields.io/badge/License-MIT-green)
![Tests](https://img.shields.io/badge/Tests-32%20passing-brightgreen)

---

## Table of Contents

- [Features](#features)
- [Project Structure](#project-structure)
- [Generated Files](#generated-files)
- [How to Build](#how-to-build)
- [How to Run](#how-to-run)
- [CLI Options](#cli-options)
- [Output Examples](#output-examples)
- [Running Tests](#running-tests)
- [Architecture](#architecture)
- [Changelog](#changelog)
- [Requirements](#requirements)
- [License](#license)

---

## Features

- **Three output formats:** CSV (semicolon-delimited), JSON, and SQL (`INSERT` statements)
- **Configurable counts:** set any number of products, sellers, and sales records
- **Reproducible output:** fixed `--seed` guarantees identical data across runs
- **Messy data mode:** inject dirty / corrupt records to simulate real-world data quality issues
- **Zero external runtime dependencies:** the fat JAR is fully self-contained
- **32 JUnit 5 unit tests** with full coverage of generators, writers, and config validation

---

## Project Structure

```
GenerateInfoFiles/
├── src/
│   ├── main/java/com/generateinfofiles/
│   │   ├── GenerateInfoFiles.java        # Entry point & CLI argument parsing
│   │   ├── config/
│   │   │   └── GeneratorConfig.java      # Fluent builder configuration
│   │   ├── generator/
│   │   │   ├── ProductGenerator.java     # Generates Product objects
│   │   │   ├── SellerGenerator.java      # Generates Seller objects
│   │   │   └── SalesGenerator.java       # Generates Sale objects
│   │   ├── model/
│   │   │   ├── Product.java
│   │   │   ├── Seller.java
│   │   │   └── Sale.java
│   │   └── writer/
│   │       ├── DataWriter.java           # Common interface
│   │       ├── CsvWriter.java
│   │       ├── JsonWriter.java
│   │       └── SqlWriter.java
│   └── test/java/com/generateinfofiles/
│       ├── config/GeneratorConfigTest.java
│       ├── generator/
│       │   ├── ProductGeneratorTest.java
│       │   ├── SellerGeneratorTest.java
│       │   └── SalesGeneratorTest.java
│       └── writer/CsvWriterTest.java
└── pom.xml
```

---

## Generated Files

### CSV (default format)

| File | Description |
|---|---|
| `products.csv` | Product catalog with category, unit price, and stock |
| `sellers.csv` | Seller list with branch, email, and phone number |
| `sales.csv` | Sales transactions with ID, calculated total, and date |

#### Column structure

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

> **Note:** The semicolon (`;`) delimiter is fully compatible with Excel and LibreOffice Calc.

### JSON format

Three files: `products.json`, `sellers.json`, `sales.json` — each a top-level object with a single array key.

### SQL format

Three files: `products.sql`, `sellers.sql`, `sales.sql` — each includes `CREATE TABLE IF NOT EXISTS` and `INSERT INTO` statements compatible with MySQL, PostgreSQL, and SQLite.

---

## How to Build

### Prerequisites

- **JDK 26** or higher ([download](https://www.oracle.com/java/technologies/downloads/))
- **Maven 3.6+** ([download](https://maven.apache.org/download.cgi))

### Build command

```bash
mvn clean package
```

This compiles the project, runs all 32 tests, and produces two JARs in `target/`:

| JAR | Description |
|---|---|
| `GenerateInfoFiles-2.0.0.jar` | Thin JAR (no dependencies bundled) |
| `GenerateInfoFiles-2.0.0-jar-with-dependencies.jar` | **Fat JAR — use this one** |

---

## How to Run

```bash
# Default: 100 products, 50 sellers, 1000 sales → CSV in current directory
java -jar target/GenerateInfoFiles-2.0.0-jar-with-dependencies.jar

# Custom record counts
java -jar target/GenerateInfoFiles-2.0.0-jar-with-dependencies.jar \
  --products 200 --sellers 80 --sales 5000

# JSON output with fixed seed (reproducible across runs)
java -jar target/GenerateInfoFiles-2.0.0-jar-with-dependencies.jar \
  --format JSON --output ./output --seed 42

# SQL output with messy / dirty data injection (20 % of records corrupted)
java -jar target/GenerateInfoFiles-2.0.0-jar-with-dependencies.jar \
  --format SQL --output ./output --messy --messy-rate 0.2

# Show help
java -jar target/GenerateInfoFiles-2.0.0-jar-with-dependencies.jar --help
```

---

## CLI Options

| Option | Default | Description |
|---|---|---|
| `--products <n>` | `100` | Number of product records to generate |
| `--sellers <n>` | `50` | Number of seller records to generate |
| `--sales <n>` | `1000` | Number of sales records to generate |
| `--format <fmt>` | `CSV` | Output format: `CSV` \| `JSON` \| `SQL` |
| `--output <dir>` | `.` | Directory where output files are written |
| `--seed <n>` | *(random)* | Long integer seed for reproducible output |
| `--messy` | *(off)* | Enable messy / dirty data injection |
| `--messy-rate <r>` | `0.05` | Fraction of records to corrupt (`0.0` – `1.0`) |
| `--help` | | Print help and exit |

---

## Output Examples

### CSV — products.csv (excerpt)

```
id;name;category;unit_price;stock
PROD_001;Smart Electronics X1;Electronics;1499.99;127
PROD_002;Eco Home Lite;Home;49.99;300
PROD_003;Pro Sports Turbo;Sports;299.99;85
```

### JSON — sellers.json (excerpt)

```json
{
  "sellers": [
    {"id": "SELL_001", "first_name": "Carlos", "last_name": "Garcia", "branch": "North", "email": "carlos.garcia1@company.com", "phone": "+1-555-123-4567"},
    {"id": "SELL_002", "first_name": "Ana",    "last_name": "Lopez",  "branch": "South", "email": "ana.lopez2@sales.net",       "phone": "+1-555-987-6543"}
  ]
}
```

### SQL — sales.sql (excerpt)

```sql
CREATE TABLE IF NOT EXISTS sales (
  sale_id      VARCHAR(12)    PRIMARY KEY,
  seller_id    VARCHAR(10),
  product_id   VARCHAR(10),
  quantity     INT            NOT NULL,
  unit_price   DECIMAL(10,2)  NOT NULL,
  total        DECIMAL(12,2)  NOT NULL,
  date         DATE           NOT NULL
);

INSERT INTO sales VALUES ('SALE_000001', 'SELL_003', 'PROD_027', 5, 299.99, 1499.95, '2024-06-15');
```

---

## Running Tests

```bash
mvn test
```

### Test coverage summary

| Test class | Tests | What it covers |
|---|---|---|
| `GeneratorConfigTest` | 7 | Default values, builder overrides, validation (zero/negative counts, out-of-range messy rate) |
| `ProductGeneratorTest` | 6 | Record count, unique IDs, price/stock ranges, seed reproducibility, null-safety |
| `SellerGeneratorTest` | 5 | Record count, unique IDs, email format, phone regex, seed reproducibility |
| `SalesGeneratorTest` | 7 | Record count, unique IDs, date ranges, total = qty × price, seller/product refs, seed reproducibility |
| `CsvWriterTest` | 7 | File creation, header correctness, row count, date/ID in data rows |
| **Total** | **32** | |

---

## Architecture

```
CLI args
   │
   ▼
GenerateInfoFiles.main()
   │  parses flags → GeneratorConfig (builder pattern)
   │
   ├─► ProductGenerator.generate() → List<Product>
   ├─► SellerGenerator.generate()  → List<Seller>
   ├─► SalesGenerator.generate()   → List<Sale>
   │
   └─► DataWriter (CSV | JSON | SQL)
           │
           └─► writes files to --output directory
```

**Key design decisions:**
- `GeneratorConfig` uses an immutable builder — all validation happens at `build()` time.
- `DataWriter` is an interface; adding a new format (e.g., Parquet, XML) only requires a new implementation.
- Each generator gets its own `Random` instance seeded from `config.getSeed() + offset` so the three datasets are independent but still reproducible together.
- Messy data injection is handled inside each generator, keeping the writer classes pure I/O.

---

## Changelog

### v2.0.0
- Full Maven project structure
- Entry point class with named CLI flags (`--products`, `--format`, `--seed`, `--messy`, …)
- JSON and SQL output formats added alongside CSV
- Fluent immutable builder pattern for `GeneratorConfig`
- Messy / dirty data injection with configurable rate
- Reproducible output via fixed random seed
- 32 JUnit 5 unit tests with `@TempDir` file-system tests
- Headers added to all CSV files; delimiter changed from `|` to `;`
- New columns: `category`, `stock`, `email`, `phone`, `sale_id`, `unit_price`, `total`
- Date range extended: 2024-01-01 → 2025-12-31
- All source code, constants, and documentation in English
- `.gitignore` for `target/`, `output/`, and IDE files

### v1.0.0
- Initial release: basic single-file CSV generation for products, sellers, and sales

---

## Requirements

- **Java 26** or higher
- **Maven 3.6+** (build only; not needed to run the fat JAR)

---

## License

MIT — see [LICENSE](LICENSE) for details.
