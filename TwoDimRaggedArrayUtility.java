package Assignment5;

import java.io.*;
import java.util.*;

public class TwoDimRaggedArrayUtility {

    public static double[][] readFile(File file) throws FileNotFoundException {
        List<double[]> list = new ArrayList<>();
        Scanner scanner = new Scanner(file);
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) continue;
            String[] tokens = line.split("\\s+");
            double[] row = new double[tokens.length];
            for (int i = 0; i < tokens.length; i++) {
                row[i] = Double.parseDouble(tokens[i]);
            }
            list.add(row);
        }
        scanner.close();
        return list.toArray(new double[list.size()][]);
    }

    public static void writeToFile(double[][] data, File file) throws FileNotFoundException {
        PrintWriter pw = new PrintWriter(file);
        for (double[] row : data) {
            for (int i = 0; i < row.length; i++) {
                if (i > 0) pw.print(" ");
                pw.print(row[i]);
            }
            pw.println();
        }
        pw.close();
    }

    public static double getTotal(double[][] data) {
        double total = 0.0;
        for (double[] row : data) {
            for (double v : row) total += v;
        }
        return total;
    }

    // Fix: average = total / number of rows (not elements)
    public static double getAverage(double[][] data) {
        double total = 0.0;
        for (double[] row : data) {
            for (double v : row) total += v;
        }
        return data.length == 0 ? 0.0 : total / data.length;
    }

    public static double getRowTotal(double[][] data, int row) {
        double total = 0.0;
        if (row >= 0 && row < data.length) {
            for (double v : data[row]) total += v;
        }
        return total;
    }

    public static double getColumnTotal(double[][] data, int col) {
        double total = 0.0;
        for (double[] row : data) {
            if (col < row.length) total += row[col];
        }
        return total;
    }

    public static double getHighestInRow(double[][] data, int row) {
        double highest = Double.NEGATIVE_INFINITY;
        for (double v : data[row]) if (v > highest) highest = v;
        return highest;
    }

    public static int getHighestInRowIndex(double[][] data, int row) {
        double highest = Double.NEGATIVE_INFINITY;
        int idx = -1;
        for (int i = 0; i < data[row].length; i++)
            if (data[row][i] > highest) {
                highest = data[row][i];
                idx = i;
            }
        return idx;
    }

    public static double getLowestInRow(double[][] data, int row) {
        double lowest = Double.POSITIVE_INFINITY;
        for (double v : data[row]) if (v < lowest) lowest = v;
        return lowest;
    }

    public static int getLowestInRowIndex(double[][] data, int row) {
        double lowest = Double.POSITIVE_INFINITY;
        int idx = -1;
        for (int i = 0; i < data[row].length; i++)
            if (data[row][i] < lowest) {
                lowest = data[row][i];
                idx = i;
            }
        return idx;
    }

    public static double getHighestInColumn(double[][] data, int col) {
        Double highest = null;
        for (double[] row : data) {
            if (col < row.length) {
                if (highest == null || row[col] > highest) highest = row[col];
            }
        }
        return (highest != null) ? highest : Double.NEGATIVE_INFINITY;
    }

    public static int getHighestInColumnIndex(double[][] data, int col) {
        Double highest = null;
        int idx = -1;
        for (int i = 0; i < data.length; i++) {
            double[] row = data[i];
            if (col < row.length) {
                if (highest == null || row[col] > highest) {
                    highest = row[col];
                    idx = i;
                }
            }
        }
        return idx;
    }

    // FIX for passing tests!
    public static double getLowestInColumn(double[][] data, int col) {
        Double lowest = null;
        for (double[] row : data) {
            if (col < row.length) {
                if (lowest == null || row[col] < lowest) {
                    lowest = row[col];
                }
            }
        }
        return (lowest != null) ? lowest : Double.POSITIVE_INFINITY;
    }

    public static int getLowestInColumnIndex(double[][] data, int col) {
        Double lowest = null;
        int idx = -1;
        for (int i = 0; i < data.length; i++) {
            double[] row = data[i];
            if (col < row.length) {
                if (lowest == null || row[col] < lowest) {
                    lowest = row[col];
                    idx = i;
                }
            }
        }
        return idx;
    }

    public static double getHighestInArray(double[][] data) {
        double highest = Double.NEGATIVE_INFINITY;
        for (double[] row : data)
            for (double v : row)
                if (v > highest) highest = v;
        return highest;
    }

    public static double getLowestInArray(double[][] data) {
        double lowest = Double.POSITIVE_INFINITY;
        for (double[] row : data)
            for (double v : row)
                if (v < lowest) lowest = v;
        return lowest;
    }
}
