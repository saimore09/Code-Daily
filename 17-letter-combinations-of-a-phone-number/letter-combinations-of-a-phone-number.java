class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        generate(digits , 0 ,current , result );
        return result;
    }
    public void generate(String digits , int index , StringBuilder current , List<String> result){
        if(index == digits.length()){
            result.add(current.toString());
            return;
        }
          String[] map = {
        "", "", "abc", "def",
        "ghi", "jkl", "mno",
        "pqrs", "tuv", "wxyz"
        };
        String letter = map[digits.charAt(index)-'0'];
        for(int i = 0 ; i < letter.length() ; i++){
            current.append(letter.charAt(i));
            generate(digits , index+1 , current , result);
            current.deleteCharAt(current.length()-1);
        }
    }
}