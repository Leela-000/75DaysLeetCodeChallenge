class Solution {
    public int oddCells(int m, int n, int[][] indices) {
        int[][] res=new int[m][n];
        for(int[] row:indices){
            int i=row[0];
            int j=row[1];
            for(int col=0;col<n;col++){
                res[i][col]++;
            }
            for(int row_=0;row_<m;row_++){
                res[row_][j]++;
            }
        }
        int count=0;
        for(int i=0;i<res.length;i++){
            for(int j=0;j<res[0].length;j++){
                if(res[i][j]%2!=0){count++;}
            }
        }
        return count;
    }
}