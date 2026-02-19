public class StringCompression {
    public static void main(String[] args) {

        char[] chars =  {'a','a','b','b','c','c','c'};

        StringCompression obj = new StringCompression();

        System.out.println(obj.stringCount(chars));

    }
    public  int stringCount(char[] chars){
        int n = chars.length;
        int i =0;
        int write = 0;

        while(i<n){
            char current = chars[i];
            int count = 0;

            while (i<n && chars[i] == current ){
                i++;
                count ++;
            }
            chars [write++] = current;

            if (count > 0){
                for(char c : String.valueOf(count).toCharArray()){
                    chars[write++] = c;
                }
            }

        }
        return write;
    }
}
