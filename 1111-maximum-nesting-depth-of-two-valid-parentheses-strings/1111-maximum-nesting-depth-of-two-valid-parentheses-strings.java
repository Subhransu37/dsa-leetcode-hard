class Solution {
    public int[] maxDepthAfterSplit(String seq) {
        int []a = new int[seq.length() ];
        
        int count  = 0 ;
        for  (int i = 0 ; i< seq.length() ; i++){
            if(seq.charAt(i) == '('){
                if(count  % 2 == 0 )a[i] =0;
                else{a[i] = 1;}
                count++;
            }
            else{
                count--;
                if(count  % 2 == 0 )a[i] =0;
                else{a[i] = 1;}
            }
        }

           
        return a;

    }   
}