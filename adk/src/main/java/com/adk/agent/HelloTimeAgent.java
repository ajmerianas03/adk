package com.adk.agent;

import com.google.adk.agents.BaseAgent;
import com.google.adk.agents.LlmAgent;
import com.google.adk.tools.Annotations.Schema;
import com.google.adk.tools.FunctionTool;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.time.ZonedDateTime;
import java.time.ZoneId;

public class HelloTimeAgent {
    public static BaseAgent ROOT_AGENT = initAgent();

    private static BaseAgent initAgent(){
        return LlmAgent.builder()
                .name("hello-time-agent")
                .description("Tells the current time in a specified city")
                .instruction("""
                You are a helpful assistant that tells the current time in a city.
                Use the 'getCurrentTime' tool for this purpose.
                """)
                .model("gemini-2.5-flash")
                .tools(FunctionTool.create(HelloTimeAgent.class, "getCurrentTime"))
                .build();
    }

 /*   @Schema(description = "Get the current time for a given city")
    public static Map<String,String> getCurrentTime(
            @Schema(name = "city", description = "Name of the city to get the time for") String city
    ){
        return Map.of(
                "city", city,
                "forecast", "The time is 10:30am."
        );
    }*/

    @Schema(description = "Get the current time for a given city")
    public static Map<String,String> getCurrentTime(
            @Schema(name = "city", description = "Name of the city to get the time for") String city
    ){
        // Step 1: Map the city name to its time zone ID.
        // This mapping is necessary because a city name like "New York"
        // isn't a valid Java ZoneId, but "America/New_York" is.
        String zoneIdString = mapCityToTimeZone(city);

        try {
            // Step 2: Get the current time in that time zone.
            ZoneId zoneId = ZoneId.of(zoneIdString);
            ZonedDateTime currentTime = ZonedDateTime.now(zoneId);

            // Step 3: Format the time for a readable output.
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a z");
            String formattedTime = currentTime.format(formatter);

            // Step 4: Return the actual time
            return Map.of(
                    "city", city,
                    "time", formattedTime // Changed 'forecast' to 'time'
            );

        } catch (Exception e) {
            // Handle cases where the city name is invalid or the mapping fails
            return Map.of(
                    "city", city,
                    "error", "Could not determine time zone for city: " + city + ". Error: " + e.getMessage()
            );
        }
    }

    // Simple helper function to map common city names to IANA Time Zone IDs
    private static String mapCityToTimeZone(String city) {
        String lowerCity = city.toLowerCase();

        if (lowerCity.contains("new york")) return "America/New_York";
        if (lowerCity.contains("london")) return "Europe/London";
        if (lowerCity.contains("tokyo")) return "Asia/Tokyo";
        if (lowerCity.contains("ahmedabad")) return "Asia/Kolkata";
        if (lowerCity.contains("mumbai")) return "Asia/Kolkata";

        // For unmapped cities, you might default to UTC or require the user to be more specific
        return "UTC";
    }
}
