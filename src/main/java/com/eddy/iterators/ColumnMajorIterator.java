package com.eddy.iterators;

import com.eddy.Matrix;

public class ColumnMajorIterator<T> extends MatrixIterator<T> {
    public ColumnMajorIterator(Matrix matrix) {
        super(0, 0, matrix);
    }

    @Override
    public boolean hasNext() {
        return super.rowIndex < super.matrix.getRows() || super.colIndex < super.matrix.getCols();
    }

    @Override
    public T next() {
        if (super.rowIndex == super.matrix.getRows() - 1) {
            super.colIndex++;
            super.rowIndex = 0;
        } else {
            super.rowIndex++;
        }

        return (T) super.matrix.numAt(super.rowIndex, super.colIndex);
    }
}