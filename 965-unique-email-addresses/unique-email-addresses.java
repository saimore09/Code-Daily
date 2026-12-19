class Solution {
    public int numUniqueEmails(String[] emails) {
        int n = emails.length;
        HashMap<String , Integer> ans = new HashMap<>();
        for(int i = 0 ; i < n ; i++){
            String s = "";
            for(int j = 0 ; j < emails[i].length() ; j++){
                if(emails[i].charAt(j)== '@'){
                    while(j < emails[i].length()){
                        s += emails[i].charAt(j);
                        j++;
                    }
                }else if(emails[i].charAt(j) == '+'){
                    while(emails[i].charAt(j) != '@'){
                        j++;
                    }
                    j--;
                }
                else if(emails[i].charAt(j) == '.') continue;
                else s += emails[i].charAt(j);
            }
            ans.put(s , 1);
        }
        return ans.size();
    }
}