class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet <Integer> set1 = new HashSet<>();
        HashSet <Integer> set2 = new HashSet<>();

        for(int num1 :nums1){
            set1.add(num1);
        }
        for(int num2 :nums2){
            set2.add(num2);
        }

        int [] arr = new int[set1.size()];

        int k = 0;

        for(int num :set1){
            if(set2.contains(num)){
                arr[k]=num;
                k++;
            }
        }

        return Arrays.copyOf(arr, k);

    }
}