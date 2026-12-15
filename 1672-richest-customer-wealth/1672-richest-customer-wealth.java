class Solution {
    public int maximumWealth(int[][] accounts) {
        int maxMoney = 0;
        int curMoney = 0;

        for(int i = 0; i < accounts.length; i++){
            curMoney = 0;

            for(int j = 0; j < accounts[i].length; j++){
                curMoney += accounts[i][j];
            }
            if(curMoney > maxMoney){
                maxMoney = curMoney;
            }
        }

        return maxMoney;
    }
}