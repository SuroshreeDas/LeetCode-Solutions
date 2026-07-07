import java.util.*;
class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {
        Arrays.sort(nums);
        int i;
        List<Integer> arrlist= new ArrayList <>();
        for(i=0;i<nums.length;i++)
        {
            if(nums[i]==target)
            {
                arrlist.add(i);
            }
        }
        return arrlist;
    }
}