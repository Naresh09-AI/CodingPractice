class TwoPointersPlain {
    public static void main(String[] args) {
        int[] nums = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
        int target = 6;
        int left = 0, right = nums.length - 1;
        System.out.println("value of nums.length is " + nums.length + " and value of right is " + right);

        while (left < right) {
            int sum = nums[left] + nums[right];
            if (sum == target) {
                System.out.println(nums[left] + " + " + nums[right] + " = " + target);
                left++;
                right--;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
    }
}
