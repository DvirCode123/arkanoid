package utils;

/**
 * The Counter class represents a simple counter that can be increased or decreased by a given value.
 * It provides methods to manipulate and retrieve the current value of the counter.
 */
public class Counter {
    private int value;

    /**
     * Increases the current value of the counter by the specified amount.
     *
     * @param number the value to add to the current counter value
     */
    public void increase(int number) {
        this.value += number;
    }

    /**
     * Decreases the current value of the counter by the specified amount.
     *
     * @param number the value to subtract from the current counter value
     */
    public void decrease(int number) {
        this.value -= number;
    }

    /**
     * Retrieves the current value of the counter.
     *
     * @return the current value of the counter as an integer
     */
    public int getValue() {
        return this.value;
    }
}
