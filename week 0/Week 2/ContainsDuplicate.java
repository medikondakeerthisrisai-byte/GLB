import java.util.HashSet;
import java.util.Set;

class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();

        for (int num : nums) {
            // Set.add(num) returns false if num is already present
            if (!seen.add(num)) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        Solution solver = new Solution();
        System.out.println(solver.containsDuplicate(new int[] { 1, 2, 3, 1 }));                   // true
        System.out.println(solver.containsDuplicate(new int[] { 1, 2, 3, 4 }));                   // false
        System.out.println(solver.containsDuplicate(new int[] { 1, 1, 1, 3, 3, 4, 3, 2, 4, 2 })); // true
    }
}