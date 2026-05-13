package com.eddy;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.eddy.exceptions.IncompatibleMatrixException;
import com.eddy.iterators.RowMajorIterator;


public class MatrixTest {
    private Matrix emptyMatrix;
    private double[][] ATemp;
    private double[][] BTemp;
    private double[][] CTemp;
    private double[][] DTemp;
    private double[][] ETemp;

    @BeforeEach
    void createMatrices() {
        this.emptyMatrix = new Matrix(5, 5);

        this.ATemp = new double[][] {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        this.BTemp = new double[][] {
            {10, 11},
            {13, 14},
            {16, 17}
        };

        this.CTemp = new double[][] {
            {-1, 4, -9},
            {16, -25, 36},
            {-49, 64, -81}
        };

        this.DTemp = new double[][] {
            {1.2, -2.3, 3.4},
            {-4.5, 5.6, -6.7},
            {7.8, -8.9, 9.0}
        };

        this.ETemp = new double[][] {
            {13.1, -14.5, -20.24, -63.86, 34.36},
            {50.57, -20.78, -88.93, 91.75, 39.48},
            {-18.95, 73.91, 99.32, -69.77, -45.32},
            {-58.33, 43.94, 73.83, 1.04, -54.01},
            {16.54, 6.45, -71.67, 73.43, 21.85}
        };
    }

    @Test
    @DisplayName("No-template construction gives a matrix of all zeros")
    void testAllZeros() {
        RowMajorIterator<BigDecimal> emptyIterator = new RowMajorIterator(this.emptyMatrix);
        BigDecimal zero = new BigDecimal("0.0");

        for (BigDecimal element : emptyIterator) {
            assertEquals(true, element.compareTo(zero) == 0);
        }
    }

    @Test
    @DisplayName("Template construction gives a matrix that is equal to the double put in")
    void testTemplateConstruction() {
        Matrix D = new Matrix(this.DTemp);

        for (int i = 0; i < D.getRows(); i++) {
            for (int j = 0; j < D.getCols(); j++) {
                assertEquals(true, D.numAt(i, j).compareTo(new BigDecimal(Double.toString(this.DTemp[i][j]))) == 0);
            }
        }
    }

    @Test
    @DisplayName("Invalid indices throw the correct exception")
    void testInvalidIndex() {
        Matrix D = new Matrix(this.DTemp);
        
        assertThrows(IndexOutOfBoundsException.class, () -> {
            D.numAt(50, 0);
        });

        assertThrows(IndexOutOfBoundsException.class, () -> {
            D.numAt(0, 50);
        });

        assertThrows(IndexOutOfBoundsException.class, () -> {
            D.numAt(-50, 0);
        });

        assertThrows(IndexOutOfBoundsException.class, () -> {
            D.numAt(0, -50);
        });
    }
    
    @Test
    @DisplayName("Matrix addition works as expected")
    void testMatrixAddition() {
        Matrix expected = new Matrix(new double[][] {
            {2.2, -0.3, 6.4},
            {-0.5, 10.6, -0.7},
            {14.8, -0.9, 18}
        });

        Matrix A = new Matrix(this.ATemp);
        Matrix D = new Matrix(this.DTemp);

        try {
            assertEquals(expected, A.addWith(D));
        } catch (IncompatibleMatrixException e) {
            IO.println("Invalid inputs");
        }
    }

    @Test
    @DisplayName("Matrix multiplication works as expected")
    void testMatrixMultiplication() {
        Matrix expected = new Matrix(new double[][] {
            {84, 90},
            {201, 216},
            {318, 342}
        });

        Matrix A = new Matrix(this.ATemp);
        Matrix B = new Matrix(this.BTemp);

        try {
            assertEquals(expected, A.multiplyWith(B));
        } catch (IncompatibleMatrixException e) {
            IO.println("Invalid inputs");
        }
    }

    @Test
    @DisplayName("Cofactor expansion works as expected")
    void testCofactorExpansion() {
        BigDecimal expected = new BigDecimal("128390692.76994");

        Matrix E = new Matrix(this.ETemp);

        try {
            assertEquals(expected, new BigDecimal(Double.toString(E.cofactorExpansionDeterminant())));
        } catch (IncompatibleMatrixException e) {
            IO.println("Invalid inputs");
        }
    }
}