package Assignment5;

/*
 * Class: CMSC203
 * Instructor: 
 * Description: Calculates holiday bonuses based on sales in ragged array
 * Due: 07/22/2024
 * Platform/compiler: Java SE
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: __________
 */

public class HolidayBonus {

    private static final double HIGH = 5000.0;
    private static final double LOW = 1000.0;
    private static final double OTHER = 2000.0;

    public static double[] calculateHolidayBonus(double[][] data) {
        double[] bonuses = new double[data.length];
        int maxCol = 0;
        for (double[] row : data) maxCol = Math.max(maxCol, row.length);

        for (int col = 0; col < maxCol; col++) {
            double maxVal = Double.NEGATIVE_INFINITY;
            double minVal = Double.POSITIVE_INFINITY;
            int maxRow = -1;
            int minRow = -1;
            int positiveCount = 0;

            // First pass: find max, min, and count positive sales
            for (int row = 0; row < data.length; row++) {
                if (col < data[row].length) {
                    double value = data[row][col];
                    if (value > 0) {
                        positiveCount++;
                        if (value > maxVal) {
                            maxVal = value;
                            maxRow = row;
                        }
                        if (value < minVal) {
                            minVal = value;
                            minRow = row;
                        }
                    }
                }
            }

            if (positiveCount == 0) continue;

            if (positiveCount == 1) {
                bonuses[maxRow] += HIGH;
            } else {
                bonuses[maxRow] += HIGH;
                if (minRow != maxRow) {
                    bonuses[minRow] += LOW;
                }
                for (int row = 0; row < data.length; row++) {
                    if (col < data[row].length && data[row][col] > 0) {
                        if (row != maxRow && row != minRow) {
                            bonuses[row] += OTHER;
                        }
                    }
                }
            }
        }
        return bonuses;
    }

    public static double calculateTotalHolidayBonus(double[][] data) {
        double total = 0.0;
        double[] bonuses = calculateHolidayBonus(data);
        for (double b : bonuses) total += b;
        return total;
    }
}