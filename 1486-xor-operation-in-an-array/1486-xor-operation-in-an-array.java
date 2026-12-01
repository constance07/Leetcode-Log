class Solution {
    public int xorOperation(int n, int start) {
        int[] nums = new int[n];
        int xor = start;
        nums[0] = start;

        for(int i = 1; i < nums.length; i++){
            nums[i] = start + 2 * i;
        }

        for(int j = 1; j < nums.length; j++){
            xor ^= nums[j];
        }

        return (int) xor;
    }
}