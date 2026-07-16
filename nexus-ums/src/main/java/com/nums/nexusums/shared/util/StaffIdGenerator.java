package com.nums.nexusums.shared.util;

import java.time.Year;
import java.security.SecureRandom;

public final class StaffIdGenerator {

    private static final String SCHOOL_PREFIX = "NUEI";
    private static final String STAFF_CORE = "STF";
    private static final SecureRandom RANDOM = new SecureRandom();

    private StaffIdGenerator() {
        throw new UnsupportedOperationException("Utility class");
    }

    /**
     * Generates a unique university staff identification number.
     * Format: SCHOOL_PREFIX/STF/DESIGNATION_PREFIX/YEAR/RANDOM_4_DIGIT
     * Example: NUEI/STF/LEC/2026/8412
     *
     * @param designationPrefix Short code representing the role (e.g., "LEC" for Lecturer, "ADM" for Admin)
     * @return A formatted staff identification string
     */
    public static String generate(String designationPrefix) {
        if (designationPrefix == null || designationPrefix.trim().isEmpty()) {
            throw new IllegalArgumentException("Designation prefix cannot be null or empty");
        }

        // 1. Get the current academic or calendar year
        int currentYear = Year.now().getValue();

        // 2. Generate a secure random number between 1000 and 9999
        int randomNumber = 1000 + RANDOM.nextInt(9000);

        // 3. Assemble using standard forward slash delimiters
        return String.format(
                "%s/%s/%s/%d/%d",
                SCHOOL_PREFIX,
                STAFF_CORE,
                designationPrefix.trim().toUpperCase(),
                currentYear,
                randomNumber
        );
    }
}
