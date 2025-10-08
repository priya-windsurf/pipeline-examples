package com.example;

import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class BuildFlavorExtractor {
    public static String extractFlavor(String branchName) {
        Pattern pattern = Pattern.compile("QA_([a-z_]+)");
        Matcher matcher = pattern.matcher(branchName);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        throw new IllegalArgumentException("Branch doesn't match pattern");
    }
}
