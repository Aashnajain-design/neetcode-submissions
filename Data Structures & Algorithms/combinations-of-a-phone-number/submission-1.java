class Solution {
    String[]map = {
        "",
        "",
        "abc",
        "def",
        "ghi",
        "jkl",
        "mno",
        "pqrs",
        "tuv",
        "wxyz"
    };
    public List<String> letterCombinations(String digits) {
        List<String>ans = new ArrayList<>();
        if(digits.length()==0){
            return ans;
        }
        backtrack(digits , 0 , new StringBuilder() , ans);
        return ans;
    }
    void backtrack(String digits , int idx , StringBuilder temp , List<String>ans){
        if(idx==digits.length()){
            ans.add(temp.toString());
            return;
        }
        String help = map[digits.charAt(idx)-'0'];
        for(int i = 0; i < help.length(); i++){
            temp.append(help.charAt(i));
            backtrack(digits , idx+1 , temp , ans);
            temp.deleteCharAt(temp.length()-1);
        }
    }
}
