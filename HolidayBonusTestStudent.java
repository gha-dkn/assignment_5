package Assignment5;

/*
 * Class: CMSC203
 * Instructor: 
 * Description: Calculates holiday bonuses for retail stores based on sales data
 * Due: 07/22/2024
 * Platform/compiler: Java SE
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: __________
 */

public class HolidayBonusTestStudent {

    // Bonus amounts
    private static final double BONUS_HIGH = 5000.0;
    private static final double BONUS_LOW  = 1000.0;
    private static final double BONUS_OTHER = 2000.0;

    /**
     * Calculate the holiday bonus for each store
     */
    public static double[] calculateHolidayBonus(double[][] data) {
        double[] bonuses = new double[data.length];
        int maxColumns = 0;

        // Find the maximum number of columns in the ragged array
        for (double[] row : data) {
            if (row.length > maxColumns) {
                maxColumns = row.length;
            }
        }

        // Process each column
        for (int col = 0; col < maxColumns; col++) {

            // Step 1: Find highest, lowest, and count of POSITIVE sales in this column
            double highest = -1;   // any negative means no positive sales yet
            double lowest = Double.MAX_VALUE;
            int highRow = -1;
            int lowRow = -1;
            int positiveCount = 0;

            for (int row = 0; row < data.length; row++) {
                if (col < data[row].length) {
                    double sale = data[row][col];
                    if (sale > 0) {  // only positive sales qualify
                        positiveCount++;
                        if (sale > highest) {
                            highest = sale;
                            highRow = row;
                        }
                        if (sale < lowest) {
                            lowest = sale;
                            lowRow = row;
                        }
                    }
                }
            }

            // Step 2: Apply bonuses based on number of positive sales
            if (positiveCount == 0) {
                // No one gets bonus in this category
                continue;
            } else if (positiveCount == 1) {
                // Only one store sold in this category → gets $5000
                bonuses[highRow] += BONUS_HIGH;
            } else {
                // Multiple stores → normal rules
                bonuses[highRow] += BONUS_HIGH;  // highest gets 5000

                // Give lowest $1000 only if it's not the same as highest
                if (lowRow != highRow) {
                    bonuses[lowRow] += BONUS_LOW;
                }

                // All OTHER stores with positive sales get $2000
                for (int row = 0; row < data.length; row++) {
                    if (col < data[row].length && data[row][col] > 0) {
                        if (row != highRow && row != lowRow) {
                            bonuses[row] += BONUS_OTHER;
                        }
                    }
                }
            }
        }

        return bonuses;
    }

    /**
     * Returns the total of all holiday bonuses
     */
    public static double calculateTotalHolidayBonus(double[][] data) {
        double total = 0.0;
        double[] bonuses = calculateHolidayBonus(data);
        for (double b : bonuses) {
            total += b;
        }
        return total;
    }
}