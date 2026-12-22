class Solution {
    public boolean isPalindrome(String s) {
        String low=s.toLowerCase();
        char[] arr=low.toCharArray();
        int n=arr.length;
        int left=0;
        int right=n-1;
        while(left<right){
            while(left<right && !Character.isLetterOrDigit(arr[left])){
                left++;
            }
            while(left<right && !Character.isLetterOrDigit(arr[right])){
                right--;
            }
            if(arr[left]==arr[right]){
                left++;
                right--;
            }
            else{
                return false;
            }
        }
        return true;
    }
}