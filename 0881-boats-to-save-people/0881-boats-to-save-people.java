class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int n=people.length,boat=0;
        int i=0,j=n-1;
        while(i<=j){
            if(i==j){
                boat++; j--;
                break;
            }
            int sum=people[i]+people[j];
            if(sum>limit){
                boat++;
                j--;
            }else{
                boat++; i++; j--;
            }
        }
        return boat;
    }
}