class Solution {
    ArrayList<Integer> removeDuplicates(int[] arr) {
        ArrayList<Integer> res = new ArrayList<>();
        int i=0,j=0;
        while(j<arr.length){
            if(arr[i] == arr[j]){
                j++; // expand window
            }else{
                res.add(arr[i]); // add unique element to the list 
                i=j; // mov i to j 
            }
        }
        res.add(arr[i]); // add last element pointed by array 
        return res;
    }
}
