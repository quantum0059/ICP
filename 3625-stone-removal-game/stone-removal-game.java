class Solution {
    public boolean canAliceWin(int n) {
        if(n<10) return false;
        n-=10;
        int turn = 9;
        int t = 0;
        while(turn>0 && turn<=n){
            n-=turn;
            turn--;
            if(t==0){
                t=1;
            }else{
                t=0;
            }
        }


        return t==1?false:true;

    }
}