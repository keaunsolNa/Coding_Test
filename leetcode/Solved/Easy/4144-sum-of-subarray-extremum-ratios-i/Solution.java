class Solution {
    public double extremumRatioSum(int[] nums) {
        
        double sum = 0;

        for (int i = 0; i < nums.length; i++) {

            double min = nums[i];
            double max = nums[i];

            for (int j = i; j < nums.length; j++) {

                min = Math.min(min, nums[j]);
                max = Math.max(max, nums[j]);

                sum += max / min;
            }
        }

        return sum;
    }
}