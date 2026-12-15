class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] arr = new int[n+m];
        int idx = 0;
        int i = 0;
        int j = 0;
        while(i<m && j<n){
            if(nums1[i] < nums2[j]){
                arr[idx] = nums1[i];
                idx++;
                i++;
            }else{
                arr[idx] = nums2[j];
                idx++;
                j++;
            }
        }
        while(j<n){
            arr[idx] = nums2[j];
            idx++;
            j++;
        }
        while(i<m){
            arr[idx] = nums1[i];
            idx++;
            i++;
        }
        for(int k=0; k<arr.length; k++){
            nums1[k] = arr[k];
        }
    }
}