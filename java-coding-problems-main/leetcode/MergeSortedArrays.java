package leetcode;

import java.util.Arrays;

public class MergeSortedArrays {
    public static void main(String[] args) {
        int nums1[] = {1,2,3,0,0,0};
        int m = 3;
        int nums2[] = {2,5,6};
        int n = 3;
        merge(nums1, m, nums2, n);
    }

    public static void merge(int[] nums1, int m, int[] nums2, int n){
        int p1 = m-1;
        int p2 = n-1;

        for(int i=nums1.length-1;i>=0;i--){
            int valAtP1 = p1>=0 ? nums1[p1] : Integer.MIN_VALUE;
            int valAtP2 = p2>=0 ? nums2[p2] : Integer.MIN_VALUE;
            if(valAtP1 > valAtP2){
                nums1[i] = valAtP1;
                p1--;
            }else{
                nums1[i] = valAtP2;
                p2--;
            }
        }
        Arrays.stream(nums1).forEach(System.out::println);
    }
}
