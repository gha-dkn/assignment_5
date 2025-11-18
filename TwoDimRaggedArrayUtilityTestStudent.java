package Assignment5;

import static org.junit.Assert.*;
import org.junit.Test;
import java.io.*;

public class TwoDimRaggedArrayUtilityTestStudent {

    // Test data sets (including negatives and ragged)
    private double[][] dataSet1 = {{1, 2, 3}, {4, 5}, {6, 7, 8}};
    private double[][] dataSet2 = {{7, 2, 9, 4}, {5}, {8, 1, 3}, {11, 6, 7, 2}};
    private double[][] dataSet3 = {{7.2, 2.5, 9.3}, {-5.9}, {8.1, 1.7}, {11.6, 6.9, 7.3, 2.7}};
    private double[][] dataSet4 = {{-2.5, -5.3, 6.1}, {-4.4, 8.2}, {2.3, -7.5}, {-4.2, 7.3, -5.9, 2.6}};

    @Test
    public void testGetTotal() {
        assertEquals(36.0, TwoDimRaggedArrayUtility.getTotal(dataSet1), 0.001);
        assertEquals(65.0, TwoDimRaggedArrayUtility.getTotal(dataSet2), 0.001);
        assertEquals(51.4, TwoDimRaggedArrayUtility.getTotal(dataSet3), 0.001);
    }

    @Test
    public void testGetAverage() {
        assertEquals(4.5, TwoDimRaggedArrayUtility.getAverage(dataSet1), 0.001);
        assertEquals(5.0, TwoDimRaggedArrayUtility.getAverage(dataSet2), 0.001);
    }

    @Test
    public void testGetRowTotal() {
        assertEquals(6.0, TwoDimRaggedArrayUtility.getRowTotal(dataSet1, 0), 0.001);
        assertEquals(9.0, TwoDimRaggedArrayUtility.getRowTotal(dataSet1, 1), 0.001);
        assertEquals(21.0, TwoDimRaggedArrayUtility.getRowTotal(dataSet1, 2), 0.001);
        assertEquals(22.0, TwoDimRaggedArrayUtility.getRowTotal(dataSet2, 0), 0.001);
    }

    @Test
    public void testGetColumnTotal() {
        assertEquals(11.0, TwoDimRaggedArrayUtility.getColumnTotal(dataSet1, 0), 0.001);
        assertEquals(14.0, TwoDimRaggedArrayUtility.getColumnTotal(dataSet1, 1), 0.001);
        assertEquals(11.0, TwoDimRaggedArrayUtility.getColumnTotal(dataSet1, 2), 0.001);
        assertEquals(8.1, TwoDimRaggedArrayUtility.getColumnTotal(dataSet3, 1), 0.001);
    }

    @Test
    public void testGetHighestInRow() {
        assertEquals(3.0, TwoDimRaggedArrayUtility.getHighestInRow(dataSet1, 0), 0.001);
        assertEquals(5.0, TwoDimRaggedArrayUtility.getHighestInRow(dataSet1, 1), 0.001);
        assertEquals(8.0, TwoDimRaggedArrayUtility.getHighestInRow(dataSet1, 2), 0.001);
    }

    @Test
    public void testGetHighestInRowIndex() {
        assertEquals(2, TwoDimRaggedArrayUtility.getHighestInRowIndex(dataSet1, 0));
        assertEquals(1, TwoDimRaggedArrayUtility.getHighestInRowIndex(dataSet1, 1));
        assertEquals(2, TwoDimRaggedArrayUtility.getHighestInRowIndex(dataSet1, 2));
    }

    @Test
    public void testGetLowestInRow() {
        assertEquals(1.0, TwoDimRaggedArrayUtility.getLowestInRow(dataSet1, 0), 0.001);
        assertEquals(4.0, TwoDimRaggedArrayUtility.getLowestInRow(dataSet1, 1), 0.001);
        assertEquals(6.0, TwoDimRaggedArrayUtility.getLowestInRow(dataSet1, 2), 0.001);
        assertEquals(-5.9, TwoDimRaggedArrayUtility.getLowestInRow(dataSet3, 1), 0.001);
    }

    @Test
    public void testGetLowestInRowIndex() {
        assertEquals(0, TwoDimRaggedArrayUtility.getLowestInRowIndex(dataSet1, 0));
        assertEquals(0, TwoDimRaggedArrayUtility.getLowestInRowIndex(dataSet1, 1));
    }

    @Test
    public void testGetHighestInColumn() {
        assertEquals(6.0, TwoDimRaggedArrayUtility.getHighestInColumn(dataSet1, 0), 0.001);
        assertEquals(7.0, TwoDimRaggedArrayUtility.getHighestInColumn(dataSet1, 1), 0.001);
        assertEquals(8.0, TwoDimRaggedArrayUtility.getHighestInColumn(dataSet1, 2), 0.001);
        assertEquals(8.2, TwoDimRaggedArrayUtility.getHighestInColumn(dataSet4, 1), 0.001);
    }

    @Test
    public void testGetHighestInColumnIndex() {
        assertEquals(2, TwoDimRaggedArrayUtility.getHighestInColumnIndex(dataSet1, 0));
        assertEquals(2, TwoDimRaggedArrayUtility.getHighestInColumnIndex(dataSet1, 1));
        assertEquals(2, TwoDimRaggedArrayUtility.getHighestInColumnIndex(dataSet1, 2));
    }

    @Test
    public void testGetLowestInColumn() {
        assertEquals(1.0, TwoDimRaggedArrayUtility.getLowestInColumn(dataSet1, 0), 0.001);
        assertEquals(2.0, TwoDimRaggedArrayUtility.getLowestInColumn(dataSet1, 1), 0.001);
        assertEquals(3.0, TwoDimRaggedArrayUtility.getLowestInColumn(dataSet1, 2), 0.001);
        assertEquals(-5.3, TwoDimRaggedArrayUtility.getLowestInColumn(dataSet4, 1), 0.001);
    }

    @Test
    public void testGetLowestInColumnIndex() {
        assertEquals(0, TwoDimRaggedArrayUtility.getLowestInColumnIndex(dataSet1, 0));
        assertEquals(0, TwoDimRaggedArrayUtility.getLowestInColumnIndex(dataSet1, 1));
    }

    @Test
    public void testReadWriteFile() throws Exception {
        double[][] original = {{10.5, 20.1}, {30}, {40.4, 50.5, 60}};
        File tempFile = File.createTempFile("test", ".dat");
        TwoDimRaggedArrayUtility.writeToFile(original, tempFile);
        double[][] readBack = TwoDimRaggedArrayUtility.readFile(tempFile);
        
        assertEquals(original.length, readBack.length);
        assertEquals(original[0].length, readBack[0].length);
        assertEquals(20.1, readBack[0][1], 0.001);
        assertEquals(30.0, readBack[1][0], 0.001);
        tempFile.delete();
    }
}