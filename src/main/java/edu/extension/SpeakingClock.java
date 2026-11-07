package edu.extension;

public class SpeakingClock {

    private final DateTimeProvider dateTimeProvider;
    private final TimeFormatter timeFormatter;

    public SpeakingClock(DateTimeProvider dateTimeProvider, TimeFormatter timeFormatter)
    {
        this.dateTimeProvider = dateTimeProvider;
        this.timeFormatter = timeFormatter;
    }

    public String call() {
        return "The time sponsored by Accuracy is: " + timeFormatter.format(dateTimeProvider.now());
    }
}
