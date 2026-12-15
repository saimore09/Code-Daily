class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if(digits.length() == 0){
            return result;
        }
        Map<Character , String> map = new HashMap<>();
        map.put('2', "abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");
        
        generate(0 , digits , map , new StringBuilder() , result);
        return result;
    }
    public void generate(int index , String digit , Map<Character , String> map , StringBuilder current , List<String> result){
        if(index == digit.length()){
            result.add(current.toString());
            return;
        }
        String letter = map.get(digit.charAt(index));
        for(int i = 0 ; i < letter.length() ; i++){
            current.append(letter.charAt(i));
            generate(index + 1 , digit , map , current , result);
            current.deleteCharAt(current.length() - 1);
        }
    }
}