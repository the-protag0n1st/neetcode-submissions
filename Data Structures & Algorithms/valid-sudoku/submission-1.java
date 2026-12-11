class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashSet<Character>[] row=new HashSet[9];
        HashSet<Character>[] col=new HashSet[9];
        HashSet<Character>[] brd=new HashSet[9];
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                row[i]=new HashSet<>();
                col[i]=new HashSet<>();
                brd[i]=new HashSet<>();
            }
        }
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                char ch=board[i][j];
                if(ch=='.')continue;
            int b=(i/3)*3 +(j/3);
            
            if(row[i].contains(ch)||col[j].contains(ch)||brd[b].contains(ch)){
                return false;
            }
            row[i].add(ch);
            col[j].add(ch);
            brd[b].add(ch);
            }
           
        }
        return true;
    }
}
