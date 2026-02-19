package Revision;

public class IsPrime {
    public boolean isPrime(int n){
        if(n<=1){
            return false;
        }
        for (int i = 2 ; i < n/2 ; i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        int n = 7;
        IsPrime obj = new IsPrime();
        boolean result;
        result = obj.isPrime(n);
        System.out.println(result);
    }
}
