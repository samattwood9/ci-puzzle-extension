package edu.extension;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

import static org.mockito.Mockito.*;

class SpeakingClockTest {

    @Test
    void call_startOfDec_returnsCorrectMessage() {
        DateTimeProvider dateTimeProvider = mock(DateTimeProvider.class);
        LocalDateTime stubDateTime = LocalDateTime.of(2026, 12, 1, 1, 1, 1);
        when(dateTimeProvider.now()).thenReturn(stubDateTime);

        SpeakingClock speakingClock = new SpeakingClock(dateTimeProvider);

        String expectedMessage = "The time sponsored by Accuracy is: 2026-12-01T01:01:01";

        String actualMessage = speakingClock.call();

        assertEquals(expectedMessage, actualMessage);
    }
}