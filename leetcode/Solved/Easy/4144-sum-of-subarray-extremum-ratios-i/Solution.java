class Solution {
    public double extremumRatioSum(int[] nums) {
        
        double sum = 0;

        for (int i = 0; i < nums.length; i++) {

            for (int j = i; j < nums.length; j++) {

                double min = Double.MAX_VALUE;
                double max = 0;

                for (int k = i; k <= j; k++) {

                    min = Math.min(min, nums[k]);
                    max = Math.max(max, nums[k]);
                }

                sum += max / min;

            }

        }

        return sum;
    }
}