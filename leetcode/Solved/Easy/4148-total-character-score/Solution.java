class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        
        char[] wordArr = word.toCharArray();
        char[] charsArr = chars.toCharArray();
        int length = limits.length;
        int score = 0;

        for (int i = 0; i < charsArr.length; i++) {

            char c = charsArr[i];
            int max = limits[i];

            for (int j = 0; j < wordArr.length; j++) {
                
                if (wordArr[j] == c && max > 0) {
                    score++;
                    max--;
                }
            }
        }

        return score;
    }
}