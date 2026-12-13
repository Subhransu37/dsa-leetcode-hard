class Solution {
    public List<Integer> getRow(int rowIndex) {
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        
        list.add(new ArrayList<>(Arrays.asList(1)));
        
        for(int i = 1 ; i <= rowIndex ; i++){
            ArrayList<Integer>a = new ArrayList<>();
            a.add(1);
            for(int j = 1 ; j <= i -1 ; j++){
                a.add(list.get(i-1).get(j-1) + list.get(i-1).get(j));
            }
            a.add(1);
            list.add(a);
        }
       return list.get(rowIndex);
    }
}