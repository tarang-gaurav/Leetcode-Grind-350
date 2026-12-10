package SlidingWindow;

import java.util.HashSet;

public class LongestSubStringWithUnique {


    public int lengthOfLongestSubstring(String s) { 
        // p w w k e w
        
        int len = s.length();
        int count=0;
        int low=0;
        HashSet<Character> set=new HashSet<>();
        for(int r=0;r<len;r++){
            
            char ch = s.charAt(r);
    
            while(set.contains(ch)){
                set.remove(ch);
                low++;
            }

            set.add(ch);
            count = Math.max(r-low+1,count);


        }
        return count;

    }
      
    public static void main(String[]args){
        LongestSubStringWithUnique k = new LongestSubStringWithUnique();
        System.out.println(k.lengthOfLongestSubstring("pwwkew"));
    }

}
