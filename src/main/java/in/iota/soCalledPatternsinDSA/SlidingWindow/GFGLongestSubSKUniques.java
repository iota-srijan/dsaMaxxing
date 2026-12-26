package in.iota.soCalledPatternsinDSA.SlidingWindow;

import java.util.HashMap;

public class GFGLongestSubSKUniques {
    public int longestKSubstring(String s, int k) {
        int low = 0, max = -1;
        HashMap<Character,Integer> freq = new HashMap<>();

        for (int high = 0; high < s.length(); high++) {

            freq.merge(s.charAt(high),1, Integer::sum);

            while (freq.size()>k){
                char c = s.charAt(low++);
                freq.merge(c,-1,Integer::sum);
                if(freq.get(c)==0){
                    freq.remove(c);
                }
            }

            if(freq.size()==k){
                max = Math.max(max,high-low+1);
            }

        }
        return max;
    }
}
