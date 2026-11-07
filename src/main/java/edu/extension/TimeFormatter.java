package edu.extension;

import java.time.LocalDateTime;

public interface TimeFormatter {
    String format(LocalDateTime dateTime);
}