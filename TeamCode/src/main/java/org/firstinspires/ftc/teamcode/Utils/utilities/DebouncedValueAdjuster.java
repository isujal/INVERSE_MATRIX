package org.firstinspires.ftc.teamcode.Utils.utilities;

public class DebouncedValueAdjuster {
    private long lastPressTime = 0;  // Time of the last valid button press
    private final long debounceDelay; // Debounce delay in milliseconds
    private final int minValue;       // Minimum value for clamping
    private final int maxValue;       // Maximum value for clamping
    private int value = 0;            // Value to adjust

    /**
     * Constructor to initialize the debounce delay and value limits.
     *
     * @param debounceDelay The minimum time (in ms) between adjustments
     * @param minValue The minimum value for clamping
     * @param maxValue The maximum value for clamping
     */
    public DebouncedValueAdjuster(long debounceDelay, int minValue, int maxValue) {
        this.debounceDelay = debounceDelay;
        this.minValue = minValue;
        this.maxValue = maxValue;
    }

    /**
     * Adjusts the value by the given amount if debounce criteria are met,
     * and clamps the result within the specified range.
     *
     * @param buttonPressed The current state of the button (true = pressed, false = not pressed)
     * @param adjustment The amount to adjust (e.g., +1 for increment, -1 for decrement)
     * @return The updated clamped value
     */
    public int update(boolean buttonPressed, int adjustment) {
        long currentTime = System.currentTimeMillis();

        // Check if the button is pressed and debounce delay has passed
        if (buttonPressed && currentTime - lastPressTime > debounceDelay) {
            value += adjustment;         // Adjust the value
            value = Math.max(minValue, Math.min(maxValue, value)); // Clamp the value
            lastPressTime = currentTime; // Update the last press time
        }

        return value; // Return the updated value
    }

    /**
     * Gets the current value.
     * @return Current value
     */
    public int getValue() {
        return value;
    }
}
