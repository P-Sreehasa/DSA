class Solution {
    public boolean canAliceWin(int[] nums) {
        int s = 0;
        int sd = 0;
        int dd = 0;
        for(int n : nums){
            s += n;
            if(n < 10){
                sd += n;
            } else{
                dd += n;
            }
        }
        boolean sdw = sd > s / 2;
        boolean ddw = dd > s / 2;
        return sdw || ddw;
    }
}
