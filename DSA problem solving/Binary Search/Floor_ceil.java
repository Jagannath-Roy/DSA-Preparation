/*Given a sorted array nums and an integer x. Find the floor and ceil of x in nums. The floor of x is the largest element in the array which is smaller than or equal to x. The ceiling of x is the smallest element in the array greater than or equal to x. If no floor or ceil exists, output -1.


Example 1

Input : nums =[3, 4, 4, 7, 8, 10], x= 5

Output: 4 7

Explanation: The floor of 5 in the array is 4, and the ceiling of 5 in the array is 7.

Example 2

Input : nums =[3, 4, 4, 7, 8, 10], x= 8

Output: 8 8

Explanation: The floor of 8 in the array is 8, and the ceiling of 8 in the array is also 8.*/

//-------------------------------------------------------------------------

import java.util.Arrays;

class Solution {
    
    public int[] getFloorAndCeil(int[] nums, int x) {
        int[] ans = {-1, -1};

        int low = 0, high = nums.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] == x) {
                ans[0] = nums[mid];
                ans[1] = nums[mid];
                return ans;
            } 
            else if (nums[mid] < x) {
                ans[0] = nums[mid];   // floor candidate
                low = mid + 1;
            } 
            else {
                ans[1] = nums[mid];   // ceil candidate
                high = mid - 1;
            }
        }
        return ans;
    }
}

class hello {
    public static void main(String[] args) {
        Solution obj = new Solution();

        int[] nums = {3, 4, 4, 7, 8, 10};
        int x = 5;

        int[] result = obj.getFloorAndCeil(nums, x);

        System.out.println("Array: " + Arrays.toString(nums));
        System.out.println("x = " + x);
        System.out.println("Floor = " + result[0]);
        System.out.println("Ceil  = " + result[1]);
    }
}
