package com.example;

public class GradleBuildCommandGenerator {
    public static String generateAssembleCommand(String flavor, int buildNumber) {
        String capitalizedFlavor = capitalize(flavor);
        return String.format("./gradlew clean assemble%sDebug -PBUILD_NUMBER=%d", 
                            capitalizedFlavor, buildNumber);
    }
    
    public static String generateCrashlyticsCommand(String flavor, int buildNumber) {
        String capitalizedFlavor = capitalize(flavor);
        return String.format("./gradlew crashlyticsUploadDistribution%sDebug -PBUILD_NUMBER=%d",
                            capitalizedFlavor, buildNumber);
    }
    
    private static String capitalize(String str) {
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }
}
