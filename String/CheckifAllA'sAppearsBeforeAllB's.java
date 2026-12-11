class Solution {
    public boolean checkString(String s) {
        int a = 0,b = 1;
        for(int i=0;i<s.length()-1;i++){
            if(s.charAt(a) == 'b' && s.charAt(b) == 'a'){
                return false;
            }
            a++;
            b++;
        }
        return true;
    }
}


//2124. Check if All A's Appears Before All B's