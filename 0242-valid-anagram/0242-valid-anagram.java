class Solution {
    public boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }
        int[] freq = new int[26];
        // first array  increase frequency in freq array 
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }
        // increase huwa freq mai element decrease karge iss pata chale ke wah element hai t mai 
        for (int i = 0; i < t.length(); i++) {
            freq[t.charAt(i) - 'a']--;
        }
        // check freq mai pahle jaisa tha waisa hai to theek hai otherwise false hai
        for (int j = 0; j < freq.length; j++) {
            if (freq[j] != 0) {
                return false;
            }
        }
        return true;
    }
}