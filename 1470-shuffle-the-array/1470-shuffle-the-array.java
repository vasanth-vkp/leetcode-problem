class Solution {
    public int[] shuffle(int[] nums, int n) {
        int left=0;
        int right=n;
        int[] arr=new int[2*n];
        for(int i=0;i<2*n;i++){
            if(i%2==0){
                arr[i]=nums[left];
                left++;
            }
            else{
                arr[i]=nums[right];
                right++;
            }
        }
        return arr;
    }
}