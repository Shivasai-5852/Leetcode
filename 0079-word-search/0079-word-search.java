class Solution {
    public boolean exist(char[][] board, String word) {
        int[] rowDir = {0, 1, 0, -1};
        int[] colDir = {1, 0, -1, 0};
        int n = board.length;
        int m = board[0].length;
        for(int i = 0; i < n; i++)
        {
            for(int j = 0; j < m; j++)
            {
                if(board[i][j] == word.charAt(0))
                {
                    if(check(0, word, i, j, board, word.length(), rowDir, colDir, n, m))
                    {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean check(int idx, String word, int i, int j, char[][] board, int len, int[] rowDir, int[] colDir, int n, int m)
    {
        if(idx == len)
        {
            return true;
        }
        if(i < 0 || i >= n || j < 0 || j >= m)
        {
            return false;
        }
        if(board[i][j] == '.' || word.charAt(idx) != board[i][j])   return false;
        char temp = board[i][j];
        board[i][j] = '.';
        for(int t = 0; t < 4; t++)
        {
            int newI = i + rowDir[t];
            int newJ = j + colDir[t];
            if(check(idx + 1, word, newI, newJ, board, len, rowDir, colDir, n, m))
            {
                return true;
            }
        }
        board[i][j] = temp;
        return false;
    }
}