class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer> a=new HashSet<>();
        int sum;
       while(n!=1){
        if(!a.add(n)){
            return false;
        }
        sum=0;
        while(n>0){
            int digit=n%10;
            sum=sum+digit*digit;
            n=n/10;

        }
        n=sum;
       }
       return true;
    
       
    }
}
