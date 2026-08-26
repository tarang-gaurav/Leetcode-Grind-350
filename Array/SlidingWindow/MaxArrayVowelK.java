package SlidingWindow;

//LC1423
public class MaxArrayVowelK {

     private boolean isVowel(char c){
        if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'
            || c == 'A' || c == 'E' ||  c == 'I' || c == 'O' || c == 'U')
            return true;
        return false;
    }
    
    public int maxVowels(String s, int k) {
        
        int l=0;
        int c=0;
        int maxC=0;

        for(int r=0;r<s.length();r++){

            // check Vowel
            char ch = s.charAt(r);
            if(isVowel(ch)){
                c++;
            }

            if(r-l+1==k){ //window size == k
                maxC = Math.max(c,maxC);
                if(isVowel(s.charAt(l))){
                    c--;
                }
                l++;
            }

        }
       
        return maxC;
        
    }

    public static void main(String [] args){
        MaxArrayVowelK a = new MaxArrayVowelK();
        System.out.println(a.maxVowels("abciiidef",3));
    }
}
