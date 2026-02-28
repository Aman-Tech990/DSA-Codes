class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n = nums1.length, m = nums2.length;
        int[] res = new int[n+m];
        int i=0, j=0, k=0;
        while (i<n && j<m) {
            if (nums1[i] <= nums2[j]) {
                res[k++] = nums1[i++];
            } else {
                res[k++] = nums2[j++];
            }
        }

        while (i<n) {
            res[k++] = nums1[i++];
        }

        while(j<m) {
            res[k++] = nums2[j++];
        }

        if (res.length % 2 != 0) {
            return (double) (res[res.length/2]);
        } else {
            int num = (res.length/2) - 1;
            return ((double)(res[num] + res[num+1]) / 2); 
        }
    }
}