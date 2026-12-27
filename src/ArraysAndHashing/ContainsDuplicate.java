// Problem: 217. Contains Duplicate (LeetCode / NeetCode)
// Approach: HashSet for O(1) average lookup
// Time Complexity: O(n) | Space Complexity: O(n)
package ArraysAndHashing;

import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate {

    public boolean hasDuplicate(int[] nums) {
        Set<Integer> dublicat = new HashSet<>();

        for (int num : nums) {
            if (dublicat.contains(num)) {
                return true;
            }
            dublicat.add(num);
        }
        return false;
    }
}
