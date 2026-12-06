package org.hunter;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 *
 * 1 2 3 4
 * 2 0 3 0
 * 3 3 0 4
 * 0 4 3 4
 *
 * 2 + 4 = 6
 *
 *
 * [
 * [1,2,3,4],
 * [5,0,7,8],
 * [0,10,11,12],
 * [13,14,15,0]
 * ]
 *
 *
 */
public class SetMatrixZeroes {

    public static void main(String [] args) {
//        int [][] matrix = new int[][]{
//                {0,1,2,0},
//                {3,4,5,2},
//                {1,3,1,5}
//        };
//        int [][] matrix = new int[][]{
//                {1,2,3,4},
//                {5,0,7,8},
//                {0,10,11,12},
//                {13,14,15,0}
//        };
        int [][] matrix = new int[][]{
                {0,0,0,5},
                {4,3,1,4},
                {0,1,1,4}, //4 is overwritten when row 0 is evaluated so it is not an original 0 by the time row 2 is being evaled but we have no way of knowing that
                {1,2,1,3},
                {0,0,1,1}
        }; //[
        // [0,0,0,0],
        // [0,0,0,4],
        // [0,0,0,0],
        // [0,0,0,3],
        // [0,0,0,0]
        // ]
//        int [][] matrix = new int[][]{
//                {0,0,0,5},
//                {4,3,1,4},
//                {0,1,1,4},
//                {1,2,1,3},
//                {0,0,1,1}
//        };
        SetMatrixZeroes s = new SetMatrixZeroes();
        s.setZeroes3(matrix);
        System.out.println("done");
    }

    Integer getFillNumber(int [][] matrix, int fillNumber) {
        for (int i = 0; i < matrix.length; ++i) {
            for (int j = 0; j < matrix[0].length; ++j) {
                if (matrix[i][j] == fillNumber) {
                    return null;
                }
            }
        }
        return fillNumber;
    }

    public void setZeroes(int[][] matrix) {
        Integer fillNumber = Integer.MAX_VALUE;
        while (true) {
            Integer tmp = getFillNumber(matrix, fillNumber);
            if (tmp != null) {
                fillNumber = tmp;
                break;
            }
            fillNumber--;
        }
        for (int i = 0; i < matrix.length; ++i) {
            for (int j = 0; j < matrix[0].length; ++j) {
                if (matrix[i][j] == 0) {
                    for (int c = 0; c < matrix[0].length; ++c) {
                        if (matrix[i][c] != 0) {
                            matrix[i][c] = fillNumber;
                        }
                    }
                }
            }
        }
        for (int i = 0; i < matrix[0].length; ++i) {
            for (int j = 0; j < matrix.length; ++j) {
                if (matrix[j][i] == 0) {
                    for (int r = 0; r < matrix.length; ++r) {
                        matrix[r][i] = 0;
                    }
                }
            }
        }
        for (int i = 0; i < matrix.length; ++i) {
            for (int j = 0; j < matrix[0].length; ++j) {
                if (matrix[i][j] == fillNumber) {
                    matrix[i][j] = 0;
                }
            }
        }
    }

    public void setZeroes2(int[][] matrix) {
        Set<Integer> rows = new HashSet<>();
        Set<Integer> cols = new HashSet<>();
        for (int i = 0; i < matrix.length; ++i) {
            for (int j = 0; j < matrix[0].length; ++j) {
                if (matrix[i][j] == 0) {
                    rows.add(i);
                    cols.add(j);
                }
            }
        }
        for (int row: rows) {
            Arrays.fill(matrix[row], 0);
        }
        for (int col: cols) {
            for (int row = 0; row < matrix.length; ++row) {
                matrix[row][col] = 0;
            }
        }
    }

    public void setZeroes3(int[][] matrix) {
        for (int i = 0; i < matrix.length; ++i) {
            boolean shouldWriteRow = false;
            boolean shouldWriteNextRows = false;
            for (int j = 0; j < matrix[0].length; ++j) {
                if (matrix[i][j] == 0) {
                    if (!shouldWriteRow) {
                        shouldWriteRow = shouldWriteRow(matrix, j);
                    }
                    shouldWriteNextRows = shouldWriteRow(matrix, j);
                    for (int r = i + 1; r < matrix.length; ++r) {
                        if (matrix[r][j] == 0 && shouldWriteNextRows) {
                            writeRow(matrix, r);
                        }
                    }
                    writeCol(matrix, j);
                }
            }
            if (shouldWriteRow) {
                writeRow(matrix, i);
            }
        }
    }

    void writeRow(int [][] matrix, int row) {
        for (int i = 0; i < matrix[0].length; ++i) {
            matrix[row][i] = 0;
        }
    }

    void writeCol(int [][] matrix, int col) {
        for (int i = 0; i < matrix.length; ++i) {
            matrix[i][col] = 0;
        }
    }

    boolean shouldWriteRow(int [][] matrix, int col) {
        if (matrix.length == 1) {
            return true;
        }
        for (int i = 0; i < matrix.length; ++i) {
            if (matrix[i][col] != 0) {
                return true;
            }
        }
        return false;
    }

}
