package SlidingWindow;

import java.util.HashMap;
import java.util.Map;

public class OccurenceOfAnagram {
    

  int search(String pat, String txt) {
        // code here
        
        // using sliding window
        
        int k = pat.length();
        Map<Character,Integer> freqMap = new HashMap<>();
        
        // Store element with their freq in freqMap
        for(int i=0;i<k;i++){
            char ch = pat.charAt(i);
            freqMap.put(ch,freqMap.getOrDefault(ch,0)+1);
        }
        
        int l=0;
        int count = k;
        int ans = 0;
        // loop over txt
        for(int r=0;r<txt.length();r++){
            
            // check whether elements are their if yes 
            // then subtract individual freq count and count
            
            char right = txt.charAt(r);
            if(freqMap.containsKey(right)){
                
                if(freqMap.get(right)>0){
                    count--;
                }
                // update elements freq now
                freqMap.put(right,freqMap.get(right)-1);
                
            }
            
            // when window is hit
            if(r-l+1==k){
                
                if(count==0){
                    ans++;// storing answer
                }
                
                // window is greater then we need to make our freqMap eligible for calculation
            
                char left = txt.charAt(l);
                if(freqMap.containsKey(left)){
                // update elements freq now
                freqMap.put(left,freqMap.get(left)+1);
                
                if(freqMap.get(left)>0){
                    count++;
                }
             }
             l++; // update the left side of window
            
            }
            


        }
        return ans;

        
    }

    public static void main(String[]args){

        OccurenceOfAnagram o  = new OccurenceOfAnagram();
        System.out.println(o.search("for","forxxorfxxxtrfo"));

        
    }
}
