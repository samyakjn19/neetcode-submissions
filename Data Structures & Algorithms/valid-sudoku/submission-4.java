class Solution {
    public boolean isValidSudoku(char[][] board) {
        int n = board.length;
        HashSet<Character>[] row = new HashSet[n];
          HashSet<Character>[] col = new HashSet[n];
            HashSet<Character>[] box = new HashSet[n];

              for(int i=0;i<n;i++){
             row[i] = new HashSet<Character>();
                col[i] = new HashSet<Character>();
                   box[i] = new HashSet<Character>();
              }
              for(int r=0;r<board.length;r++){

                      for(int c=0;c<board[0].length;c++){

                        char var = board[r][c];

                        if(var == '.'){
                            continue;
                        }

                        if(row[r].contains(var)){
                            return false;
                        }
                        row[r].add(var);

                        if(col[c].contains(var)){
                            return false;
                        }
                        col[c].add(var);

                        int boxindex = 3*(r/3) + (c/3);
                        if(box[boxindex].contains(var)){
                            return false;
                        }
                            box[boxindex].add(var);
                            
                            
                            
                            }
  }
  return true;
  
  
  }}


