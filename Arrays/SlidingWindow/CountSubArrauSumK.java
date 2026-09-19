package SlidingWindow;

public class CountSubArrauSumK {

public int subarraySum(int[] nums, int k) {
        // 1 , 2 , 3  K = 3
        int l=0,count=0,r=0;
        int sum=0;
        while(l<nums.length && r<nums.length){

            sum+=nums[r];

            while(sum>k){
                sum-=nums[l];
                l++;
            }

            if(sum==k){
                count++;
            }
            r++;
        }
        return count;
    }
        
    public static void main(String[]args){
        CountSubArrauSumK k = new CountSubArrauSumK();
        System.out.println(k.subarraySum(new int[]{1,2,3},3));
    }
}
