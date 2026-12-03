class Solution {
    public static ArrayList<String> subset(String str,String s,ArrayList<String> res,int idx){
        // Base case 
        if(idx == s.length()){
            res.add(str);
            return res;
        }
        // recursive case 
        char ch = s.charAt(idx);
        subset(str+ch,s,res,idx+1); // pick charecter 
        subset(str,s,res,idx+1); // skip 
        return res;
    }
    public ArrayList<String> powerSet(String s) {
        ArrayList<String> res = new ArrayList<>();
        return subset("",s,res,0);
    }
}
