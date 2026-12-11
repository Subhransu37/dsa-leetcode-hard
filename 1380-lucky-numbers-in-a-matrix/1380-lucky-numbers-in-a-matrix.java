class Solution {
    public List<Integer> luckyNumbers(int[][] mat) {
        int mincol = 0 ;
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = 0 ; i < mat.length ; i++){
            boolean lucky = true ;
            for(int j = 0 ; j < mat[0].length ; j++){

                if(mat[i][mincol] > mat[i][j]){
                    mincol = j ;
                }
            }
            int value = mat[i][mincol];

            for(int j = 0 ; j < mat.length ; j++){
                if(mat[j][mincol] > value){
                    lucky = false;
                    break;
                }
            }
            if(lucky){
                list.add(value);
            }


        }
        return list;
    }
}