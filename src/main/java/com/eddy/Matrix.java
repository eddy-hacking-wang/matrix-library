package com.eddy;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;

import com.eddy.exceptions.IncompatibleMatrixException;

public class Matrix {
    private final BigDecimal[][] numbers;
    private final int rows;
    private final int cols;

    /**
     * Creates a matrix that is initialized to zero.
     */
    public Matrix(int rows, int cols) {
        this.numbers = new BigDecimal[rows][cols];
        this.rows = rows;
        this.cols = cols;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                this.numbers[i][j] = new BigDecimal("0.0");
            }
        }
    }

    public Matrix(double[][] initialized) {
        this.rows = initialized.length;
        this.cols = initialized[0].length;
        this.numbers = new BigDecimal[this.rows][this.cols];

        for (int i = 0; i < initialized.length; i++) {
            for (int j = 0; j < initialized[0].length; j++) {
                this.numbers[i][j] = new BigDecimal(Double.toString(initialized[i][j]));
            }
        }
    }

    public int getRows() {
        return this.rows;
    }

    public int getCols() {
        return this.cols;
    }

    public BigDecimal numAt(int rowIndex, int colIndex) throws IndexOutOfBoundsException {
        return this.numbers[rowIndex][colIndex];
    }

    /**
     * This method returns a completely new matrix. Deals with incompatible matrices, too.
     */
    public Matrix addWith(Matrix other) throws IncompatibleMatrixException {
        if (this.rows != other.rows || this.cols != other.cols) {
            throw new IncompatibleMatrixException();
        }

        Matrix toReturn = new Matrix(this.rows, this.cols);

        for (int i = 0; i < toReturn.numbers.length; i++) {
            for (int j = 0; j < toReturn.numbers.length; j++) {
                toReturn.numbers[i][j] = this.numbers[i][j].add(other.numbers[i][j]);
            }
        }

        return toReturn;
    }

    /**
     * Because matrix multiplication is not commutative, doing A.multiplyWith(B) is akin to A x B, not B x A.
     * This method returns a completely new matrix. Deals with incompatible matrices, too.
     */
    public Matrix multiplyWith(Matrix other) throws IncompatibleMatrixException {
        if (this.cols != other.rows) {
            throw new IncompatibleMatrixException();
        }

        Matrix toReturn = new Matrix(this.rows, other.cols);

        for (int i = 0; i < toReturn.rows; i++) {
            for (int j = 0; j < toReturn.cols; j++) {
                for (int k = 0; k < this.cols; k++) {
                    toReturn.numbers[i][j] = toReturn.numbers[i][j].add(this.numbers[i][k].multiply(other.numbers[k][j]));
                }
            }
        }

        return toReturn;
    }

    /**
     * Calculates the determinant of a matrix using cofactor expansion to five decimal places.
     * Deals with non-square matrices.
     */
    public double cofactorExpansionDeterminant() throws IncompatibleMatrixException {
        if (this.rows != this.cols) {
            throw new IncompatibleMatrixException();
        }

        return this.cofactorExpansionHelper().setScale(5, RoundingMode.DOWN).doubleValue();
    }

    private BigDecimal cofactorExpansionHelper() {
        if (this.rows == 1) {
            return this.numbers[0][0];
        } else if (this.rows == 2) {
            BigDecimal determinant = this.numbers[0][0].multiply(this.numbers[1][1]).subtract(this.numbers[0][1].multiply(this.numbers[1][0]));
            return determinant;
        }
        
        BigDecimal total = new BigDecimal("0.0");

        for (int j = 0; j < this.cols; j++) {
            int sign = j % 2 == 0 ? 1 : -1;

            Matrix minorMatrix = new Matrix(this.rows - 1, this.cols - 1);

            for (int i = 1; i < this.rows; i++) {
                for (int k = 0; k < this.cols; k++) {
                    if (k < j) {
                        minorMatrix.numbers[i-1][k] = this.numbers[i][k];
                    } else if (k > j) {
                        minorMatrix.numbers[i-1][k-1] = this.numbers[i][k];
                    }
                }
            }

            BigDecimal cofactor = this.numbers[0][j].multiply(minorMatrix.cofactorExpansionHelper()).multiply(new BigDecimal(Integer.toString(sign)));
            total = total.add(cofactor);

        }

        return total;
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof Matrix)) {
            return false;
        }

        Matrix otherMatrix = (Matrix) other;

        if (this.rows != otherMatrix.rows || this.cols != otherMatrix.cols) {
            return false;
        }

        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.cols; j++) {
                if (this.numbers[i][j].compareTo(otherMatrix.numbers[i][j]) != 0) {
                    return false;
                }
            }
        }

        return true;
    }

    @Override
    public String toString() {
        StringBuilder matrix = new StringBuilder();

        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.cols; j++) {
                matrix.append(this.numbers[i][j]);
                
                if (j < this.cols - 1) {
                    matrix.append(' ');
                }
            }

            matrix.append('\n');
        }
        
        return matrix.toString();
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 13 * hash + Arrays.deepHashCode(this.numbers);
        hash = 13 * hash + this.rows;
        hash = 13 * hash + this.cols;
        return hash;
    }
}