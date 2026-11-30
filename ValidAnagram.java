/*242. Valid Anagram

Given two strings s and t, return true if t is an anagram of s, and false otherwise.

 

Example 1:

Input: s = "anagram", t = "nagaram"

Output: true

Example 2:

Input: s = "rat", t = "car"

Output: false

 

Constraints:

1 <= s.length, t.length <= 5 * 104
s and t consist of lowercase English letters.*/


import java.util.*;
class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> m=new HashMap<>();

        if(s.length()!=t.length())
            return false;
        else{
            for(char ch:s.toCharArray()){
                if(m.containsKey(ch)){
                    m.put(ch,m.get(ch)+1);
                }
                else{
                    m.put(ch,1);
                }
            } 
            for(char ch:t.toCharArray()){
                if(m.containsKey(ch)){
                    m.put(ch,m.get(ch)-1);
                }
                else{
                    return false;
                }
            }
        }

        for(var i:m.entrySet()){
            if(i.getValue()!=0)
            return false;
        }
        
        return true;
    }
}
