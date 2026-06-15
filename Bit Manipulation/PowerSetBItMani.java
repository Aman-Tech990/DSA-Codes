// Online Java Compiler
// Use this editor to write, compile and run your Java code online

import java.util.*;

class Main {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3};
        
        int n = nums.length;
        int subsets = (1 << n);
        List<List<Integer>> res = new ArrayList<>();
        
        for (int num=0; num<subsets-1; num++) {
            List<Integer> curr = new ArrayList<>();
            for (int i=0; i<n; i++) {
                if ((num & (1 << i)) != 0) {
                    curr.add(nums[i]);
                }
            }
            res.add(curr);
        }
        
        for(List<Integer> row: res) {
            System.out.println(row);
        }
    }
}