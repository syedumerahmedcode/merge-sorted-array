import java.util.Arrays;

public class Solution {

    public void merge(int[] nums1, int m, int[] nums2, int n) {

        /**
         * Pointers for nums1, nums2 and the end of the merged array
         */
        int p1 = m - 1, p2 = n - 1, i = m + n - 1;

        /**
         * Merge in reverse order
         * while pointer 2 does not reach to the evry first element of the array
         */
        while (p2 >= 0) {
            if (p1 >= 0 && nums1[p1] > nums2[p2]) {
                /**
                 * whichever value is smaller is placed at the index location
                 * and corresponding pointers is decremented
                 */
                nums1[i] = nums1[p1];
                p1--;
            } else {
                nums1[i] = nums2[p2];
                p2--;
            }
            /**
             * Reduce the index location so that it traverses towards start of the array
             */
            i--;
        }
        System.out.println("The merged sorted array looks like the following: " + Arrays.toString(nums1));
    }

}
