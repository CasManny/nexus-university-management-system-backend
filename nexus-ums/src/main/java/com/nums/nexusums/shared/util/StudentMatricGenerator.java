package com.nums.nexusums.shared.util;

import java.time.Year;
import java.security.SecureRandom;

public final class StudentMatricGenerator {

    private static final String SCHOOL_PREFIX = "NUEI";
    private static final SecureRandom RANDOM = new SecureRandom();

    private StudentMatricGenerator() {
        throw new UnsupportedOperationException("Utility class");
    }

    /**
     * Generates a unique student matriculation number.
     * Format: SCHOOL_PREFIX/DEPT_CODE/YEAR/RANDOM_4_DIGIT
     * Example: NUEI/MECH/2026/4178
     *
     * @param departmentCode The short code for the department (e.g., "MECH", "COMP")
     * @return A formatted student matriculation number string
     */
    public static String generateMatricNumber(String departmentCode) {
        if (departmentCode == null || departmentCode.trim().isEmpty()) {
            throw new IllegalArgumentException("Department code cannot be null or empty");
        }

        // 1. Get the current academic or admission year
        int currentYear = Year.now().getValue();

        // 2. Generate a highly secure random number between 1000 and 9999
        int randomNumber = 1000 + RANDOM.nextInt(9000);

        // 3. Assemble using standard slash delimiters
        return String.format(
                "%s/%s/%d/%d",
                SCHOOL_PREFIX,
                departmentCode.trim().toUpperCase(),
                currentYear,
                randomNumber
        );
    }
}
