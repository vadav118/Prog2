class Cleaner {
    private  Cleaner(){
        System.out.println("Can't");
    }

    static public String stringCleaner(String s1){
        return s1.replace(" ", "").replace("\n", "");
    }
}
