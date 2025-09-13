package group.litfish.litfishgroupquotations.practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedList;

public class test {

    public static int[] maxSlidingWindow(int[] nums, int k) {
        LinkedList<Integer> res = new LinkedList<>();
        Comparator<Integer> comparator = new Comparator<>() {
            public int compare(Integer o1, Integer o2) {
                return o2 - o1;
            }
        };
        res.removeFirst();
        for (int i = 0; i <= nums.length - k; i++) {
            ArrayList<Integer> temp = new ArrayList<>();

            for (int j = 0; j < k; j++) {
                temp.add(nums[i + j]);
            }

            temp.sort(comparator);
            res.add(temp.get(0));
        }
        return res.stream().mapToInt(Integer::intValue).toArray();
    }

    public static void main(String[] args) {
        int[] input = {1,3,-1,-3,5,3,6,7};
        int[] ints = maxSlidingWindow(input, 3);
        System.out.println(Arrays.toString(ints));
    }
}
