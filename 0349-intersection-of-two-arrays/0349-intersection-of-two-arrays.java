class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set1 =new HashSet<>();
        for(int n: nums1){
            set1.add(n);
        }
        Set<Integer> resultSet=new HashSet<>();
        for(int i: nums2){
            if(set1.contains(i)){
                resultSet.add(i);
            }
        }
        int j=0;
        int result[]=new int[resultSet.size()];
        for(int k:resultSet){
            result[j++]=k;
        }
        return result;
    }
}