package leetcode;

public class ArrayContainsDuplicate {
    public static void main(String[] args) {
        int[] array1 = {1, 2, 3, 4, 5}; // No duplicates
        int[] array2 = {1, 2, 3, 4, 1}; // Duplicate (1)
        int[] array3 = {}; // Edge case
        int[] array4 = {3, 1, 3, 4, 2}; // Duplicate (3)

        //System.out.println("Array1 has duplicates: " + hasDuplicates(array1));
        System.out.println("Array2 has duplicates: " + hasDuplicates(array2));
        //System.out.println("Array3 has duplicates: " + hasDuplicates(array3));
        //System.out.println("Array4 has duplicates: " + hasDuplicates(array4));
    }

    public static boolean hasDuplicates(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return false;
        }

        for (int i = 0; i < nums.length; i++) {
            int index = Math.abs(nums[i]) - 1; // Convert value to 0-based index
            if (index >= nums.length) {
                continue; // Skip if out of bounds (alternative: return false)
            }
            if (nums[index] < 0) {
                return true; // Already marked → duplicate
            }
            nums[index] = -nums[index]; // Mark as visited
        }
        return false;
    }
}
