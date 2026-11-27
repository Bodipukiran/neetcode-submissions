class Solution {
    public int search(int[] nums, int tar) {
        
        int l=0;
        int r = nums.length-1;

        while(l <= r){
            int mid = (l+r)/2;

            if(nums[mid] == tar) return mid;

            else if(nums[l] <= nums[mid]){
                if(nums[l]<= tar && nums[mid] > tar) r = mid -1;
                else l = mid + 1;

            }
            else{
                if(nums[r] >= tar && nums[mid] < tar) l = mid +1;
                else r = mid - 1;
            }

        }

        return -1;
    }
}
