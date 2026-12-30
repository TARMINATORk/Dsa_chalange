class Solution {
    public boolean isPalindrome(int x) {
        int rev=0;
        if(x<0)
        {
            return false;
        }
        int n=x;
        while(x>0)
        {
            int rim=x%10;
            rev=rev*10+rim;
            x=x/10;
        }

        if(rev==n){
            return true;
        }

        return false;
    }
}