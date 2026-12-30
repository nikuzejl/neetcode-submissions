class Solution {
    public int[] twoSum(int[] nums, int target) {
        /* Brute force
        for (int i=0; i< nums.length - 1; i++){
            for(int j=i+1; j<nums.length; j++){
                if (nums[i] + nums[j] == target)
                   return new int[]{i,j};
            }
        }
        return new int[0];
        */

        int[] original = nums.clone();
        Arrays.sort(nums);
        int left = 0;
        int right = nums.length - 1;

        while(left < right){
            int currentSum = nums[left] + nums[right];
            if(currentSum == target){
                int idx1 = findIndexOf(original, nums[left]);
                int idx2 = findIndexOf(original, nums[right]);

                if (idx1 < idx2){
                    return new int[]{idx1, idx2}; 
                }
                else{
                    return new int[]{idx2, idx1};
                }
            }
            else if(currentSum < target){
                left++;
            }
            else{
                right--;
            }
        }

        return new int[0];

    }

    private int findIndexOf(int[] arr, int value){
        for(int i =0; i < arr.length; i++){
            if (arr[i] == value)
                return i;
        }
        return -1;
    }
}
