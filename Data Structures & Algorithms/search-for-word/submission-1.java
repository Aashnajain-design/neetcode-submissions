class Solution {
    public boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;
        boolean[][]vis = new boolean[m][n];
         for(int i = 0; i < m; i++){
         for(int j = 0; j <n; j++){
             if(help(board, word ,i , j , m , n ,0 , vis)){
                return true;
             }
         }
         }
         return false;
    }
    boolean help(char[][]board, String word , int row , int col , int m , int n , int idx , boolean[][]vis){
         if(row < 0 || col < 0  || row >= m || col >= n || board[row][col]!=word.charAt(idx) || vis[row][col]){
            return false;
         }
         if(idx==word.length()-1){
            return true;
         }
         vis[row][col] = true;
         boolean found = help(board, word , row+1 , col , m , n , idx+1 , vis)||
         help(board, word , row-1 , col , m , n , idx+1 , vis)||
         help(board, word , row , col+1 , m , n , idx+1 , vis)||
         help(board, word , row , col-1 , m , n , idx+1 , vis);
         vis[row][col]= false;
         return found;
         
    }
}
