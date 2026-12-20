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
        System.out.println(f.fourSum(new int []{
                -3,-2,-1,0,0,1,2,3
        }, 0));

    }

    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> dedupe = new ArrayList<>();
        for (int i = 3; i < nums.length; ++i) {
            if (nums.length - 1 == i || nums[i] != nums[i + 1]) {
                long diff = target - nums[i];
                threeSum(nums, i, diff, ans, dedupe);
            }
        }
        return ans;
    }

    private void threeSum(int [] nums, int index, long target, List<List<Integer>> ans, List<Integer> dedupe) {
        for (int i = 2; i < index; ++i) {
            if (i == index - 1 || nums[i] != nums[i + 1]) {
                long diff = target - nums[i];
                twoSum(nums, i, diff, ans, index, dedupe);
            }
        }
    }

    private void twoSum(int [] nums, int index, long target, List<List<Integer>> ans, int index1, List<Integer> dedupe) {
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
                if (dedupe.isEmpty() ||
                        !(dedupe.get(0) == nums[low] &&
                                dedupe.get(1) == nums[high] &&
                                dedupe.get(2)== nums[index] &&
                                dedupe.get(3) == nums[index1])
                ) {
                    ans.add(List.of(
                            nums[low],
                            nums[high],
                            nums[index],
                            nums[index1]
                    ));
                    if (dedupe.isEmpty()) {
                        dedupe.add(nums[low]);
                        dedupe.add(nums[high]);
                        dedupe.add(nums[index]);
                        dedupe.add(nums[index1]);
                    }else {
                        dedupe.set(0, nums[low]);
                        dedupe.set(1, nums[high]);
                        dedupe.set(2, nums[index]);
                        dedupe.set(3, nums[index1]);
                    }
                }
                ++low;
                --high;
            }
        }
    }


    public List<List<Integer>> fourSum2(int[] nums, int target) {
        Arrays.sort(nums);
        return kSum(nums, target, 0, 4);
    }

    public List<List<Integer>> kSum(int[] nums, long target, int start, int k) {
        List<List<Integer>> res = new ArrayList<>();

        // If we have run out of numbers to add, return res.
        if (start == nums.length) {
            return res;
        }

        // There are k remaining values to add to the sum. The
        // average of these values is at least target / k.
        long average_value = target / k;

        // We cannot obtain a sum of target if the smallest value
        // in nums is greater than target / k or if the largest
        // value in nums is smaller than target / k.
        if (
                nums[start] > average_value || average_value > nums[nums.length - 1]
        ) {
            return res;
        }

        if (k == 2) {
            return twoSum(nums, target, start);
        }

        for (int i = start; i < nums.length; ++i) {
            if (i == start || nums[i - 1] != nums[i]) {
                for (List<Integer> subset : kSum(
                        nums,
                        target - nums[i],
                        i + 1,
                        k - 1
                )) {
                    res.add(new ArrayList<>(Arrays.asList(nums[i])));
                    res.get(res.size() - 1).addAll(subset);
                }
            }
        }

        return res;
    }

    public List<List<Integer>> twoSum(int[] nums, long target, int start) {
        List<List<Integer>> res = new ArrayList<>();
        Set<Long> s = new HashSet<>();

        for (int i = start; i < nums.length; ++i) {
            if (res.isEmpty() || res.get(res.size() - 1).get(1) != nums[i]) {
                if (s.contains(target - nums[i])) {
                    res.add(Arrays.asList((int) target - nums[i], nums[i]));
                }
            }
            s.add((long) nums[i]);
        }

        return res;
    }

}
