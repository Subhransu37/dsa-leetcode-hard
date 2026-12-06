class Solution {
    public int beautySum(String s) {
        int  ans =  0 ; 
        for(int i = 0 ; i < s.length() ; i++){
            HashMap<Character  , Integer> so = new HashMap<>();
            for(int j = i ; j <s.length() ; j++){
                char c = s.charAt(j);
                so.put(c, so.getOrDefault(c , 0)+1);

                int max =0; 
                int min = Integer.MAX_VALUE;

                for(int n : so.values()){
                    max = Math.max(n , max);
                    min = Math.min(n , min);
                }
                ans += max - min;
            }
            
        }
        return ans ;

    }
}