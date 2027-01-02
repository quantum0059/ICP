class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int secondMax = Integer.MIN_VALUE;

        for(char c: s.toCharArray()){
            if(Character.isDigit(c)){
                int x = Integer.parseInt(String.valueOf(c));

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