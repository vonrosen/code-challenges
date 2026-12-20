package org.hunter;

import java.util.*;

public class FourSum {

    public static void main(String [] args) {
        FourSum f = new FourSum();
        System.out.println(f.fourSum(new int []{
                1,0,-1,0,-2,2
        }, 0));
        System.out.println(f.fourSum(new int []{
                2,2,2,2,2
        }, 8));
        System.out.println(f.fourSum(new int []{
                1000000000,1000000000,1000000000,1000000000
        }, -294967296));

    }

    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        Set<String> set = new HashSet<>();
        for (int i = 3; i < nums.length; ++i) {
            long diff = target - nums[i];
            threeSum(nums, i, target - nums[i], ans, set);
        }
        return ans;
    }

    private void threeSum(int [] nums, int index, long target, List<List<Integer>> ans, Set<String> set) {
        for (int i = 0; i < index; ++i) {
            long diff = target - nums[i];
            twoSum(nums, i, diff, ans, index, set);
        }
    }

    private void twoSum(int [] nums, int index, long target, List<List<Integer>> ans, int index1, Set<String> set) {
        int low = 0;
        int high = index - 1;
        while (low < high) {
            long lowValue = nums[low];
            long highValue = nums[high];
            long sum = lowValue + highValue;
            if (sum < target) {
                ++low;
            }else if (sum > target) {
                --high;
            }else {
                String key = String.valueOf(nums[low]) +
                        nums[high] +
                        nums[index] +
                        nums[index1];
                if (!set.contains(key)) {
                    ans.add(List.of(
                            nums[low],
                            nums[high],
                            nums[index],
                            nums[index1]
                    ));
                    set.add(key);
                }
                ++low;
                --high;
            }
        }
    }

}
