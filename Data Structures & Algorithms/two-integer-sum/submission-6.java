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
    Map<Integer, Integer> map = new HashMap<>();

    for (int i = 0; i < nums.length; i++) {
        int complement = target - nums[i];

        if (map.containsKey(complement)) {
            return new int[]{map.get(complement), i};
        }

        map.put(nums[i], i);
    }

    return new int[]{};
}
}

    //     int[] original = nums.clone();
    //     Arrays.sort(nums);
    //     int left = 0;
    //     int right = nums.length - 1;

    //     while(left < right){
    //         int currentSum = nums[left] + nums[right];
    //         if(currentSum == target){
    //             List<Integer> idx1 = findIndexOf(original, nums[left]);
    //             List<Integer> idx2 = findIndexOf(original, nums[right]);

    //             if (idx1.size() == 2){
    //                 return new int[]{idx1.get(0), idx1.get(1)}; 
    //             }
    //             else{
    //                 var first = idx1.get(0);
    //                 var second = idx2.get(0);
    //                 if(first < second){
    //                     return new int[]{first, second};
    //                 }
    //                 else{
    //                     return new int[]{second, first};
    //                 }  
    //             }
    //         }
    //         else if(currentSum < target){
    //             left++;
    //         }
    //         else{
    //             right--;
    //         }
    //     }

    //     return new int[0];

    // }

    // private List<Integer> findIndexOf(int[] arr, int value){
    //     List<Integer> list = new ArrayList<>();

    //     for(int i =0; i < arr.length; i++){
    //         if (arr[i] == value)
    //             list.add(i);
    //     }
    //     return list;
    // }
// }
