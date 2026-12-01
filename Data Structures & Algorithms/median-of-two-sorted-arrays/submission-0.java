class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
       int a = nums1.length ;
        int b =nums2.length ;
int [] arr = new int[a+b];
int i =0;
int j =0;
int k =0;
while(i<a && j<b){
    if(nums1[i]<nums2[j]){
        arr[k] = nums1[i];
        i++;
    }else{
        arr[k] = nums2[j];
 j++;   }
    k++;
}while(i < a){
    arr[k] = nums1[i];
    i++;
    k++;
}
while(j < b){
    arr[k] = nums2[j];
    j++;
    k++;
}
int n = arr.length;

if(n % 2 == 1) {
    return arr[n / 2];
} else {
    return (arr[n / 2 - 1] + (double) arr[n / 2]) / 2;
}

    }
}
