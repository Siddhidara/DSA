class Solution {
    public int findPoisonedDuration(int[] timeSeries, int duration) {
        int n=timeSeries.length;
        int diff=0;
        int total=0;
        for(int i=1;i<n;i++)
        {
            diff=timeSeries[i]-timeSeries[i-1];
            if(diff<duration)
            {
                total+=diff;
            }
            else
            {
                total+=duration;
            }
        }
        return total+duration;
    }
}