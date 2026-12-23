class Solution {
    public int calculate(String s) {
        int res = 0;
        int sign = 1;
        Deque<Integer> stack = new ArrayDeque<>();

        for(int i=0; i<s.length(); i++) {
            if(s.charAt(i) >= '0' && s.charAt(i) <= '9') {
                int num = 0;

                while(i < s.length() && s.charAt(i) >= '0' && s.charAt(i) <= '9') {
                    num = num * 10 + (s.charAt(i) - '0');
                    i++;
                }
                res += sign * num;
                i--;
            } else if(s.charAt(i) == '+') {
                sign = 1;
            } else if(s.charAt(i) == '-') {
                sign = -1;
            } else if(s.charAt(i) == '(') {
                stack.push(res);
                stack.push(sign);
                res = 0;
                sign = 1;
            } else if(s.charAt(i) == ')') {
                int prevSign = stack.pop();
                int prevRes = stack.pop();

                res = prevRes + prevSign * res;
            }
        }
        return res;
    }
}