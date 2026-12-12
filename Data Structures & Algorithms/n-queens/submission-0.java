class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>>ans = new ArrayList<>();
        char[][]board = new char[n][n];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                board[i][j]='.';
            }
        }
        backtrack(board , 0 , new ArrayList<>() , ans , n);
        return ans;
    }
    void backtrack(char[][]board , int row , List<String>temp , List<List<String>>ans , int n){
        if(row==n){
            ArrayList<String>res = new ArrayList<>();
            for(int i = 0; i < n; i++){
                res.add(new String(board[i]));
            }
        
        ans.add(res);
        return;
        }
          for(int j = 0; j < board.length; j++){
            if(safe(board , row , j , n)){
                board[row][j] = 'Q';
                backtrack(board , row+1 , temp , ans , n);
                board[row][j]='.';
            }
          }
    }
    boolean safe(char[][]board , int row , int col , int n){
        for(int i = 0; i < n; i++){
            if(board[i][col]=='Q'){
                return false;
            }
        }
        for(int j = 0; j < n; j++){
            if(board[row][j]=='Q'){
                return false;
            }
        }
        for(int i = row-1 , j = col-1; i>=0 && j>=0; i-- , j--){
            if(board[i][j]=='Q'){
                return false;
            }
        }
        for(int i = row-1 , j = col+1; i>=0 && j < n; i-- , j++){
            if(board[i][j]=='Q'){
                return false;
            }
        }
        return true;
    }
}
