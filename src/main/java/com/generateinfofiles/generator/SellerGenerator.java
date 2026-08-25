package com.generateinfofiles.generator;

import com.generateinfofiles.config.GeneratorConfig;
import com.generateinfofiles.model.Seller;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Generates a list of Seller objects with randomized attributes.
 */
public class SellerGenerator {

    private static final String[] FIRST_NAMES = {
        "Carlos", "Ana", "Luis", "Martha", "Peter", "Sofia",
        "Diego", "Laura", "Miguel", "Valentina", "Andrew", "Camila",
        "Joseph", "Isabella", "Alexander", "Daniela", "Sebastian", "Fernanda"
    };

    private static final String[] LAST_NAMES = {
        "Garcia", "Lopez", "Martinez", "Gonzalez", "Rodriguez",
        "Hernandez", "Perez", "Sanchez", "Ramirez", "Torres",
        "Flores", "Rivera", "Gomez", "Diaz", "Cruz"
    };

    private static final String[] BRANCHES = {
        "North", "South", "East", "West", "Central",
        "Main Plaza", "Industrial Zone", "Airport", "Coast", "Highland"
    };

    private static final String[] DOMAINS = {
        "company.com", "sales.net", "corp.org", "mail.co"
    };

    private final GeneratorConfig config;
    private final Random random;

    public SellerGenerator(GeneratorConfig config) {
        this.config = config;
        this.random = config.getSeed() != null ? new Random(config.getSeed() + 1) : new Random();
    }

    /** Generates the configured number of sellers. */
    public List<Seller> generate() {
        List<Seller> sellers = new ArrayList<>(config.getNumSellers());
        for (int i = 1; i <= config.getNumSellers(); i++) {
            sellers.add(buildSeller(i));
        }
        return sellers;
    }

    private Seller buildSeller(int index) {
        String id        = String.format("SELL_%03d", index);
        String firstName = FIRST_NAMES[random.nextInt(FIRST_NAMES.length)];
        String lastName  = LAST_NAMES [random.nextInt(LAST_NAMES.length)];
        String branch    = BRANCHES   [random.nextInt(BRANCHES.length)];
        String email     = buildEmail(firstName, lastName, index);
        String phone     = buildPhone();

        if (config.isMessyData() && random.nextDouble() < config.getMessyRate()) {
            email = random.nextBoolean() ? "N/A" : email.replace("@", "AT");
        }

        return new Seller(id, firstName, lastName, branch, email, phone);
    }

    private String buildEmail(String firstName, String lastName, int index) {
        String domain = DOMAINS[random.nextInt(DOMAINS.length)];
        return firstName.toLowerCase() + "." + lastName.toLowerCase() + index + "@" + domain;
    }

    private String buildPhone() {
        return String.format("+1-%03d-%03d-%04d",
                random.nextInt(1000), random.nextInt(1000), random.nextInt(10000));
    }
}