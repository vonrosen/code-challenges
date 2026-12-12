package org.hunter;

public class Search2DMatrix {

    public static void main(String [] args) {
        Search2DMatrix s = new Search2DMatrix();
        System.out.println(s.searchMatrix(
                new int [][] {{1,3,5,7},{10,11,16,20},{23,30,34,60}},
                3
                )
        );
        System.out.println(s.searchMatrix(
                        new int [][] {{1,3,5,7},{10,11,16,20},{23,30,34,60}},
                        13
                )
        );
    }

    public boolean searchMatrix(int[][] matrix, int target) {
        int length = matrix.length * matrix[0].length;
        int low = 0;
        int high = length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int row = mid / matrix[0].length;
            int col = mid % matrix[0].length;
            int value = matrix[row][col];
            if (value < target) {
                low = mid + 1;
            } else if (value > target) {
                high = mid - 1;
            } else {
                return true;
            }
        }
        return false;
    }
}
