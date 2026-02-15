class Hammingv2 {
    public static int getHammingLength(String s1, String s2){
        int len=0;
        if(s1.length()!=s2.length()) len=-1;
        else{
            for (int idx = 0; idx < s1.length(); idx++) {
                if (s1.charAt(idx)!=s2.charAt(idx)) {
                    len++;
                }    
            }
        }

        return len;
    }
}