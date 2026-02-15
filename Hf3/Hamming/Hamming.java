class Hamming {
    private int len;
    public Hamming(String s1,String s2){
        if(s1.length()!=s2.length()) this.len=-1;
        else{
            this.len=0;
            for (int idx = 0; idx < s1.length(); idx++) {
                if (s1.charAt(idx)!=s2.charAt(idx)) {
                    this.len++;
                }    
            }
        }
    }

    public int getHammingLen(){
        return this.len;
    }
}
