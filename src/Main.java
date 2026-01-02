// Sum of N Even Numbers
// Write a function receiving an `int n`, and returns the sum of the first n even numbers.

public class Main {
    public static int sum(int n){
        int s = 0 ;
        int evens = 0 ;
        for(int i = 1 ;evens < n ; i++){
            if(i % 2 == 0){
                s = s + i ;
                evens++ ;
            }
        }
        return s ;

    }
    public static void main(String[] args){
        System.out.println(sum(6)) ;
    }

}
