class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> a=new HashSet<>();
        int[] arr=new int[nums1.length];
        int count=0;
        for(int i=0;i<nums1.length;i++){
            for(int j=0;j<nums2.length;j++){
                if(nums1[i]==nums2[j]&& a.add(nums1[i])){
                   arr[count++]=nums1[i];
                }
            }
        }
        return Arrays.copyOf(arr,count);
    }
}