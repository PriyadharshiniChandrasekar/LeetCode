class Solution {
    public boolean isPalindrome(int x) {
        int  n=x, sum=0,r=0;
        boolean isPalindrome=true;
        while(n>0) {
            r = n % 10;
            sum=(sum*10)+r;
            n=n/10;

        }
        if(sum!=x) {
          return isPalindrome =false;
        }
        else {
            return isPalindrome;
        }
    }  
    
}