class Solution {
    public int maxProfit(int[] price) {
        int minsofar=Integer.MAX_VALUE;
        int maxprofit=0;
        int len = price.length;

        for(int i =0; i < len;i++){
            if(price[i] < minsofar){
                minsofar = price[i];
            }
            if(price[i]-minsofar>maxprofit){
                maxprofit = price[i]-minsofar;
            }
        }

        

        return maxprofit;
        
    }
}