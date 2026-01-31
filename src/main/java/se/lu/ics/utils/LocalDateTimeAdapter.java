package se.lu.ics.utils;

import com.google.gson.*;
import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * A custom Gson adapter for serializing and deserializing LocalTime.
 * Converts LocalDateTime objects to and from JSON strings using a specific format.
 */
public class LocalDateTimeAdapter implements JsonDeserializer<LocalDateTime>, JsonSerializer<LocalDateTime> {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Parses a date string into a LocalDateTime object using a predefined format.
     * not used since we only deserialize.
     */
    public static LocalDateTime parseDate(String dateString) {
        try {
            return LocalDateTime.parse(dateString, FORMATTER);
        } catch (DateTimeParseException ex) {
            throw new JsonParseException("Failed to parse LocalDateTime: " + dateString, ex);
        }
    }

    /**
     * Deserializes a JSON element into a LocalDateTime object.
     * Handles variations in whitespace characters.
     * returns a LocalDateTime object.
     */
    @Override
    public LocalDateTime deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context)
            throws JsonParseException {
        try {
            String dateString = json.getAsString().replace("\u202F", " ").replace("\u00A0", " ");
            return parseDate(dateString);
        } catch (Exception e) {
            throw new JsonParseException("Failed to parse LocalDateTime: " + json.getAsString(), e);
        }
    }

    /**
     * Serializes a LocalDateTime object into a JSON element.
     * Formats the date using the predefined pattern. (not used since we only deserialize)
     */
    @Override
    public JsonElement serialize(LocalDateTime dateTime, Type typeOfSrc, JsonSerializationContext context) {
        return new JsonPrimitive(dateTime.format(FORMATTER)); // Default to FORMATTER for serialization
    }
}