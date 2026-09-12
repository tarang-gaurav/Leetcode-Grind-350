package SlidingWindow;
import java.util.*;

public class SlidingWindowMax {

    // nums = [1,3,-1,-3,5,3,6,7], k = 3

    public int[] maxSlidingWindow(int[] nums, int k) {

    int n = nums.length;
    int[] ans = new int[n - k + 1];

    Deque<Integer> deq = new ArrayDeque<>();

    int l = 0;
    int c = 0;

    for (int r = 0; r < n; r++) {

        while (!deq.isEmpty() && deq.peekLast() < nums[r]) {
            deq.removeLast();
        }

        deq.addLast(nums[r]);

        if (r - l + 1 == k) {

            ans[c++] = deq.peekFirst();

            if (deq.peekFirst() == nums[l]) {
                deq.removeFirst();
            }

            l++;
        }
    }

    return ans;
}
    

    public static void main(String[]args){
    SlidingWindowMax m = new SlidingWindowMax();
    System.out.println(Arrays.toString(m.maxSlidingWindow(new int[]{1,3,-1,-3,5,3,6,7},3)));
    }
}
