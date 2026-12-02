class Solution {
    public int removeDuplicates(int[] arr) {
        int len = arr.length;
        if (arr.length == 0) {
            return 0;
        }
        int x = 0;
        for(int i =0;i<len;i++){
            if(arr[x]!=arr[i]){
                x++;
                arr[x]=arr[i];
            }
        }
        return x+1;
        
    }
}