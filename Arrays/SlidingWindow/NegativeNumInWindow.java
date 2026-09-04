package SlidingWindow;
import java.util.Arrays;
import java.util.Deque;
import java.util.ArrayDeque;

public class NegativeNumInWindow {

    private int[] getFirstNegativeNumInWindowOptimal(int[]arr , int k){

        int len = arr.length;
        int[] ans = new int[len-k+1];
        int l = 0;
        Deque<Integer> deq = new ArrayDeque<>();
        int c=0;

        for(int r=0; r<len ; r++){

            if(arr[r]<0){
                deq.addLast(arr[r]);
            }

            if(r-l+1 == k){ // window hits

                if(!deq.isEmpty()){
                    ans[c] = deq.peekFirst(); // we only retrieve but doesnt remove it from deque because when that value can be true for next window as well
                }
                else{
                    ans[c] = 0;
                }
                c++;
                
                if(arr[l]<0 && !deq.isEmpty()){
                    deq.removeFirst();
                }
                l++;
                
            }
        }


        return ans;

    }

    private int[] getFirstNegativeNumInWindow(int[]arr , int k){

        int[] ans = new int[arr.length-k+1];
        int c=0;
        boolean isFirst=true;
        

        // 12,-1,-7,8,-15,30,1

        // i = 0 , 1 ,
        // j = 0 , 1 , 2
        // c = 0 , 1
        // ans = -1, , , , 

        for(int i=0;i<arr.length-k+1;i++){

            for(int j=i;j<i+k;j++){

                if(arr[j]<0 && isFirst==true){
                    ans[c]=arr[j];
                    c++;
                    isFirst=false;
                }
            }
            isFirst=true;
        }
        return ans;


    }
    
    public static void main (String[] args){
        NegativeNumInWindow n = new NegativeNumInWindow();
        int[] res = n.getFirstNegativeNumInWindowOptimal(new int[]{12,-1,-7,8,-15,30,1},3);
        Arrays.stream(res).forEach(System.out::println);
        
    }

}
