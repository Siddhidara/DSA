class Solution {
    public int thirdMax(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        int  max=1;
        int  ele = 0;
        for(int i=n-1;i>0;i--)
        {
            if(max==3)
            {
                return ele;
            }
            if(nums[i] != nums[i-1])
            {
                max++;
                ele=nums[i-1];
                System.out.println(ele);
            }
        }
        if(max==3)
        {
            return ele;
        }
        return nums[n-1];
    }
}