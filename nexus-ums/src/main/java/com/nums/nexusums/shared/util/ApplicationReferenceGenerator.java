package com.nums.nexusums.shared.util;

import java.time.Year;
import java.util.UUID;

public final class ApplicationReferenceGenerator {

    private static final String PREFIX = "NUEI";

    private ApplicationReferenceGenerator() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static String generate(UUID id) {
        String code = id.toString()
                .replace("-", "")
                .substring(0, 10)
                .toUpperCase();

        return String.format(
                "%s-%d-%s",
                PREFIX,
                Year.now().getValue(),
                code
        );
    }
}