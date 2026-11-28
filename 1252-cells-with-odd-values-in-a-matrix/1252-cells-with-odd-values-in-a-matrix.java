// class Solution {
//     public int oddCells(int m, int n, int[][] indices) {
//         int[][] res=new int[m][n];
//         for(int[] row:indices){
//             int i=row[0];
//             int j=row[1];
//             for(int col=0;col<n;col++){
//                 res[i][col]++;
//             }
//             for(int row_=0;row_<m;row_++){
//                 res[row_][j]++;
//             }
//         }
//         int count=0;
//         for(int i=0;i<res.length;i++){
//             for(int j=0;j<res[0].length;j++){
//                 if(res[i][j]%2!=0){count++;}
//             }
//         }
//         return count;
//     }
// }




class Solution {
    public int oddCells(int m, int n, int[][] indices) {

        int[] rows = new int[m];
        int[] cols = new int[n];

        // Count row and column increments
        for (int[] index : indices) {
            rows[index[0]]++;
            cols[index[1]]++;
        }

        int oddRows = 0;
        int oddCols = 0;

        // Count rows with odd increments
        for (int i = 0; i < m; i++) {
            if (rows[i] % 2 != 0) {
                oddRows++;
            }
        }

        // Count columns with odd increments
        for (int j = 0; j < n; j++) {
            if (cols[j] % 2 != 0) {
                oddCols++;
            }
        }

        // Calculate odd cells
        return oddRows * (n - oddCols)
             + (m - oddRows) * oddCols;
    }
}
