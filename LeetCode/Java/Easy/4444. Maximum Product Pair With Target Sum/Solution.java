class Solution {
    public int[] maxProductPair(int[] nums, int target) {
        int []ans = new int[]{-1,-1};
        long max = Long.MIN_VALUE;
        for(int i = 0; i < nums.length; i++){
            for(int j = 0; j < nums.length;j++){
                if( i != j && nums[i] + nums[j] == target && nums[i] > nums[j]){
                    long product = (long) nums[i] * nums[j];
                    if(product > max){
                        max = product;
                        ans = new int[]{i,j};
                    }
                    else if(product == max){
                        if(nums[i] < nums[ans[0]]){
                            ans = new int[]{i,j};
                        }
                    }
                    
                }
            }
        }
        return ans;
    }
}