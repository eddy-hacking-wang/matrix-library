package com.eddy.iterators;

import com.eddy.Matrix;

/**
 * Note that in order to avoid forcing the Matrix class to store a generic, which it shouldn't have to do
 * because it only works with Doubles,
 */

public class RowMajorIterator<T> extends MatrixIterator<T> {
    public RowMajorIterator(Matrix matrix) {
        super(0, 0, matrix);
    }

    @Override
    public boolean hasNext() {
        return super.rowIndex < super.matrix.getRows();
    }

    @Override
    public T next() {
        T toReturn = (T) super.matrix.numAt(super.rowIndex, super.colIndex);

        if (super.colIndex == super.matrix.getCols() - 1) {
            super.rowIndex++;
            super.colIndex = 0;
        } else {
            super.colIndex++;
        }

        return toReturn;
    }
}