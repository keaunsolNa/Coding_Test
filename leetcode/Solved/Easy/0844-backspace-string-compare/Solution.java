class Solution {
    public boolean backspaceCompare(String s, String t) {

        int i = nextCharIndex(s, s.length() - 1);
        int j = nextCharIndex(t, t.length() - 1);

        while (i >= 0 && j >= 0) {

            if (s.charAt(i) != t.charAt(j)) {
                return false;
            }

            i = nextCharIndex(s, i - 1);
            j = nextCharIndex(t, j - 1);
        }

        return i < 0 && j < 0;
    }

    // index 이하에서 백스페이스로 지워지지 않는 가장 가까운 문자의 위치 (없으면 음수)
    private int nextCharIndex(String str, int index) {

        int remover = 0;

        while (index >= 0 && (str.charAt(index) == '#' || remover > 0)) {

            remover += str.charAt(index) == '#' ? 1 : -1;
            index--;
        }

        return index;
    }
}