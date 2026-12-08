
class Solution {
    public String truncateSentence(String s, int k) {

        String[] str = s.split(" ");

        String[] finalstr = new String[k];

        for(int i = 0; i < k; i++){
            finalstr[i] = str[i];
        }

        return String.join(" ", finalstr);
    }
}
