class Solution {
    public boolean isValidSudoku(char[][] board) {
        boolean[][] rows= new boolean[9][9];
        boolean[][] columns= new boolean[9][9];
        boolean[][] box= new boolean[9][9];

        for(int i=0;i<rows.length;i++){
            for(int j=0;j<columns.length;j++){
                if(board[i][j]=='.'){
                    continue;
                }
                int num=board[i][j]-'1';
                int boxitem= 3*(i/3)+(j/3);

                if(rows[i][num] || columns[j][num] || box[boxitem][num]){
                    return false;
                }
                rows[i][num]=true;
                columns[j][num]=true;
                box[boxitem][num]=true;
            }
        }
        return true;
    }
}
