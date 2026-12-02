class Solution {
    public int[] findPeakGrid(int[][] mat) {
        int row = mat.length ;
        int col = mat[0].length ;

        int f = 0 ;
        int l = col -1 ;
        int  mid = 0 ;
        while(f <= l){
            mid = f+ (l -f) /2;
            int mc = 0 ;
            for(int  i = 0; i< row ; i++){
                if(mat[i][mid] > mat[mc][mid])mc = i ;
            }

            int left  = mid - 1 >= 0 ?mat[mc][mid - 1 ] : -1;
            int right = mid + 1 <= col- 1 ?mat[mc][mid + 1] : -1;

            if(mat[mc][mid] > left && mat[mc][mid] > right){
                return new int[]{mc , mid};
            }

            else if(right  > mat[mc][mid])f= mid + 1;
            else { l= mid - 1 ;}
        }
        return new int[]{-1 , -1 };
    }
}