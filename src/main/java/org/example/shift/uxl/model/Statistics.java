package org.example.shift.uxl.model;

public class Statistics {
    private final DataType type;
    private long count = 0;

    // Для чисел
    private long minLong = Long.MAX_VALUE;
    private long maxLong = Long.MIN_VALUE;
    private double minDouble = Double.MAX_VALUE;
    private double maxDouble = -Double.MAX_VALUE;
    private double sum = 0.0;

    // Для строк
    private int minLength = Integer.MAX_VALUE;
    private int maxLength = Integer.MIN_VALUE;

    public Statistics(DataType type) {
        this.type = type;
    }

    public void addValue(String value) {
        count++;

        switch (type) {
            case INTEGER -> {
                long num = Long.parseLong(value);
                minLong = Math.min(minLong, num);
                maxLong = Math.max(maxLong, num);
                sum += num;
            }
            case FLOAT -> {
                double num = Double.parseDouble(value);
                minDouble = Math.min(minDouble, num);
                maxDouble = Math.max(maxDouble, num);
                sum += num;
            }
            case STRING -> {
                int len = value.length();
                minLength = Math.min(minLength, len);
                maxLength = Math.max(maxLength, len);
            }
        }
    }

    public void print(boolean fullStats) {
        if (count == 0) return;

        System.out.print(type + ": " + count);

        if (fullStats) {
            printFullDetails();
        }
        System.out.println();
    }

    private void printFullDetails() {
        if (type == DataType.INTEGER && count > 0) {
            System.out.printf(" | Min: %d | Max: %d | Sum: %d | Avg: %.2f",
                    minLong, maxLong, (long) sum, sum / count);
        } else if (type == DataType.FLOAT && count > 0) {
            System.out.printf(" | Min: %.6f | Max: %.6f | Sum: %.6f | Avg: %.6f",
                    minDouble, maxDouble, sum, sum / count);
        } else if (type == DataType.STRING && count > 0) {
            System.out.printf(" | Shortest: %d | Longest: %d", minLength, maxLength);
        }
    }

    public long getCount() {
        return count;
    }
}