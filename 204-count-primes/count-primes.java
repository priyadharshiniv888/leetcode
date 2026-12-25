class Solution {
    public int countPrimes(int n) {
        int count1=0;
        if(n>2) count1=1;
        if(n==0 &&n==1){
            return 0;
        }
        else {

            int count=0;
        for(int i=3;i<n;i=i+2){
            count=0;
            for(int j=3;j*j<=i;j=j+2){
                if(i%j==0){
                    count++;
                    break;
                }
            }
            if(count==0){
                count1++;
            }
             }
        }
        return count1;


        
    }
}