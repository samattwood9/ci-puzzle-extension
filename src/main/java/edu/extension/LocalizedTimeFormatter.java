package edu.extension;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;

public class LocalizedTimeFormatter implements TimeFormatter {
    private final DateTimeFormatter formatter = DateTimeFormatter.ofLocalizedDateTime(
            FormatStyle.MEDIUM,
            FormatStyle.SHORT
    );

    @Override
    public String format(LocalDateTime dateTime) {
        return formatter.format(dateTime);
    }
}