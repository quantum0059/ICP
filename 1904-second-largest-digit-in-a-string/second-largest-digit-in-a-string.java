class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int secondMax = Integer.MIN_VALUE;

        for(char c: s.toCharArray()){
            if(c >= '0' && c <= '9'){
                int x =c - '0';

                if(x>max){
                    secondMax = max;
                    max=x;
                }else if(x<max && x>secondMax){
                    secondMax = x;
                }
            }
        }

        return secondMax == Integer.MIN_VALUE?-1:secondMax;
    }
}