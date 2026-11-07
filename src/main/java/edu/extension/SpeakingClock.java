package edu.extension;

public class SpeakingClock {

    DateTimeProvider dateTimeProvider;

    public SpeakingClock(DateTimeProvider dateTimeProvider)
    {
        this.dateTimeProvider = dateTimeProvider;
    }

    public String call() {
        return "The time sponsored by Accuracy is: " + dateTimeProvider.now();
    }
}
