package edu.extension;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

import static org.mockito.Mockito.*;

class SpeakingClockTest {

    @Test
    void call_withLocalizedFormatter_usesMachineLocale() {
        DateTimeProvider dateTimeProvider = mock(DateTimeProvider.class);
        LocalDateTime stubDateTime = LocalDateTime.of(2026, 12, 1, 1, 1, 1);
        when(dateTimeProvider.now()).thenReturn(stubDateTime);

        SpeakingClock speakingClock = new SpeakingClock(dateTimeProvider, new LocalizedTimeFormatter());

        String expectedMessage = "The time sponsored by Accuracy is: 1 Dec 2026, 01:01";

        String actualMessage = speakingClock.call();

        assertEquals(expectedMessage, actualMessage);
    }

    @Test
    void call_withFormatterTestDouble_returnsStableMessage() {
        DateTimeProvider dateTimeProvider = mock(DateTimeProvider.class);
        TimeFormatter timeFormatter = mock(TimeFormatter.class);
        LocalDateTime stubDateTime = LocalDateTime.of(2026, 12, 1, 1, 1, 1);
        when(dateTimeProvider.now()).thenReturn(stubDateTime);
        when(timeFormatter.format(stubDateTime)).thenReturn("01:01 on Dec 1, 2026");

        SpeakingClock speakingClock = new SpeakingClock(dateTimeProvider, timeFormatter);

        String actualMessage = speakingClock.call();

        assertEquals("The time sponsored by Accuracy is: 01:01 on Dec 1, 2026", actualMessage);
    }
}