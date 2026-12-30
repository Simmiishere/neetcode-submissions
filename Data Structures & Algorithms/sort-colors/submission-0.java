class Solution {
    public void sortColors(int[] nums) {

       int left= 0;
       for(int i=0;i<nums.length;i++){
        left=i;
        for(int j=i+1;j<nums.length;j++){
            if(nums[left]>nums[j]){
                left = j;
            }
        }

        int temp = nums[left];
        nums[left]= nums[i];
        nums[i]=temp;



       }

    }
}