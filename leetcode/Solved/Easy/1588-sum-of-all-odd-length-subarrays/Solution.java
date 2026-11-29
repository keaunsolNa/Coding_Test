class Solution {
    public int sumOddLengthSubarrays(int[] arr) {

        // oddSum / evenSum: 직전 인덱스에서 끝나는 홀수 / 짝수 길이 부분 배열의 합.
        // 점화식이 바로 앞 값만 참조하므로 길이 n 배열 대신 변수 두 개로 충분하다.
        int oddSum = arr[0];
        int evenSum = 0;
        int totalSum = oddSum;

        for (int i = 1; i < arr.length; ++i) {

            // i 에서 끝나는 홀수 길이 = (i - 1 에서 끝나는 짝수 길이 i / 2 개) + arr[i] 단독 1개
            int nextOddSum = evenSum + arr[i] * (i / 2 + 1);
            // i 에서 끝나는 짝수 길이 = i - 1 에서 끝나는 홀수 길이 (i + 1) / 2 개
            int nextEvenSum = oddSum + arr[i] * ((i + 1) / 2);

            oddSum = nextOddSum;
            evenSum = nextEvenSum;
            totalSum += oddSum;
        }

        return totalSum;
    }
}
