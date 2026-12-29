class Solution {
    public boolean backspaceCompare(String s, String t) {
        
        String removeS = "";
        String removeT = "";
        char[] sArr = s.toCharArray();
        char[] tArr = t.toCharArray();
        int remover = 0;

        for (int i = sArr.length - 1; i >= 0; i--) {

            if (sArr[i] == '#') {

                remover++;                
                continue;
            }

            else if (remover > 0) {
                remover--;
                continue;
            }

            removeS += sArr[i] + "";
        }

        remover = 0;
        
        for (int i = tArr.length - 1; i >= 0; i--) {

            if (tArr[i] == '#') {

                remover++;                
                continue;
            }

            else if (remover > 0) {
                remover--;
                continue;
            }

            removeT += tArr[i] + "";
        }

        
        System.out.println(removeS + "-" + removeT);
        
        return removeS.equals(removeT);
    }
}