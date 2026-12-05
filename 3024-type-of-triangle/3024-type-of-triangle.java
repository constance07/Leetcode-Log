class Solution {
    public String triangleType(int[] nums) {
        String triangleType = "none";

        if (nums[0] + nums[1] > nums[2] && nums[0] + nums[2] > nums[1] && nums[1] + nums[2] > nums[0]) {
            if (nums[0] == nums[1] && nums[1] == nums[2] && nums[0] == nums[2]) {
                triangleType = "equilateral";
            } else if (nums[0] == nums[1] || nums[0] == nums[2] || nums[1] == nums[2]) {
                triangleType = "isosceles";
            } else if (nums[0] != nums[1] && nums[0] != nums[2] && nums[1] != nums[2]) {
                triangleType = "scalene";
            }
        }

        return triangleType;
    }
}