package SlidingWindow;

public class LongRepeatReplaceChar {

    private int LongRepeatReplaceChar(String s, int k){
        
        int low=0,maxLen=0,maxFreq=0;
        int[] freq = new int[26];

        for(int r=0;r<s.length();r++){

            char ch = s.charAt(r);
            freq[ch-'A']++;

            maxFreq = Math.max(maxFreq,freq[ch-'A']);
            while((r-low+1)-maxFreq>k){
                int c = s.charAt(low);
                freq[c-'A']--;
                low++;
            }
            maxLen = Math.max(maxLen,r-low+1);

        }

        return maxLen;
    }

    public static void main(String[] args) {
        LongRepeatReplaceChar l = new LongRepeatReplaceChar();
        System.out.println(l.LongRepeatReplaceChar("AABABBA",1));

    }
}
