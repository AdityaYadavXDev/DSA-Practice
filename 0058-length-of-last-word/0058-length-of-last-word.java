class Solution {
    public int lengthOfLastWord(String s) {
        // we create a word arr to store trim and spilt space --HelloWorld
        // \\s+ use for remove inside multiple space in sentence 
        String word[] = s.trim().split("\\s+");   

        // we find first last word in word array word.length-1 = 4 index is moon so, then calculate moon length use length() return it
        return word[word.length-1].length();
    }
}