class Solution {
    public long maximumValueSum(int[][] board) {
        int n = board.length, m = board[0].length;
        int[][][] nums = new int[n][3][2];

        for(int i = 0; i < n; i++){
            int l = Integer.MIN_VALUE, sl = Integer.MIN_VALUE, tl = Integer.MIN_VALUE;
            int yl = -1, ysl = -1, ytl = -1;
            for(int j = 0; j < m; j++){
                if(board[i][j] > l){
                    tl = sl;
                    ytl = ysl;
                    sl = l;
                    ysl = yl;
                    l = board[i][j];
                    yl = j;
                }
                else if(board[i][j] > sl){
                    ytl = ysl;
                    tl = sl;
                    sl = board[i][j];
                    ysl = j;
                }
                else if(board[i][j] > tl){
                    tl = board[i][j];
                    ytl = j;
                }
            }
            nums[i][0][0] = l;
            nums[i][0][1] = yl;
            nums[i][1][0] = sl;
            nums[i][1][1] = ysl;
            nums[i][2][0] = tl;
            nums[i][2][1] = ytl;
        }

        long ans = Long.MIN_VALUE;

        for(int i = 0; i < n; i++){
            for(int[] ele1 : nums[i]){
                long first = ele1[0];
                int firstCol = ele1[1];
                for(int j = 0; j < n; j++){
                    if(i == j) continue;

                    for(int[] ele2 : nums[j]){
                        long second = ele2[0];
                        int secondCol = ele2[1];
                        if(firstCol == secondCol) continue;

                        for(int k = 0; k < n; k++){
                            if(i == k || j == k) continue;

                            for(int[] ele3 : nums[k]){
                                long third = ele3[0];
                                int thirdCol = ele3[1];

                                if(firstCol == thirdCol || secondCol == thirdCol) continue;

                                ans = Math.max(ans, first + second + third);
                            }
                        }
                    }
                }
            }
        }

        return ans;
    }
}