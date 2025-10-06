public class str {


    public static String compressString(String str){
        if(str == null || str.isEmpty()){
            return str;
        }

        StringBuilder compressed= new StringBuilder();
        int count=0;

        for(int i=0;i<str.length();i++){
            count++;

        if(i+1 >=str.length() || str.charAt(i) != str.charAt(i+1)  ){
            compressed.append(str.charAt(i)).append(count);
            count=0;
        }
        }
        return compressed.length() < str.length() ? compressed.toString() : str;
    }
    public static void main(String[] args) {
        String input="aabccccaaa";
        System.out.println("original: "+input);
        System.out.println("compressed: "+ compressString(input));
        
    }
    
}
