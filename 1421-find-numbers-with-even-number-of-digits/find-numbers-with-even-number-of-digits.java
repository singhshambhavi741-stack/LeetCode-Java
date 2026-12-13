class Solution {
    public int findNumbers(int[] nums) {

        int count = 0;

        for (int i = 0; i < nums.length; i++) {

            if (hasEvenDigits(nums[i])) {
                count++;
            }
        }

        return count;
    }


    public boolean hasEvenDigits(int num) {

        int digitsCount = 0;

        while (num > 0) {

            digitsCount++;
            num = num / 10;
        }

        return digitsCount % 2 == 0;
    }
}