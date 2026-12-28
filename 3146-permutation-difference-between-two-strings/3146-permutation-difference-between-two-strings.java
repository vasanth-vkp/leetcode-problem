class Solution {
    public int findPermutationDifference(String s, String t) {
        
        HashMap<Character,ArrayList<Integer>>map=new HashMap<>();
        char[] arr1=s.toCharArray();
        for(int i=0;i<s.length();i++){
            map.putIfAbsent(arr1[i],new ArrayList<>());
            map.get(arr1[i]).add(i);
        }
        char[] arr2=t.toCharArray();
        for(int i=0;i<s.length();i++){
            map.putIfAbsent(arr2[i],new ArrayList<>());
            map.get(arr2[i]).add(i);
        }
        int count=0;
        for(int i=0;i<s.length();i++){
            char ch=arr1[i];
            ArrayList<Integer>ls=map.get(ch);
            count+=Math.abs(ls.get(0)-ls.get(1));
        }
        return count;
    }
}