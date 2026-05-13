package com.eddy.iterators;

import java.util.Iterator;

import com.eddy.Matrix;

public abstract class MatrixIterator<T> implements Iterator<T>, Iterable<T> {
    protected int rowIndex;
    protected int colIndex;
    protected Matrix matrix;

    public MatrixIterator(int startRow, int startCol, Matrix matrix) {
        this.rowIndex = startRow;
        this.colIndex = startCol;
        this.matrix = matrix;
    }

    @Override
    public Iterator<T> iterator() {
        return this;
    }
}