import java.util.Scanner;
class sumprocountofnum{
    public static void main(String args[]){
        int num=356789;
        int sum=0;
        int product=1;
        int count=0;
        int rev=0;
        while(num!=0){
            int ld=num%10;
            sum=sum+ld;
            product=product*ld;
            num=num/10;
            count++;
            rev=rev*10+ld;
        }
        System.out.println(sum);
        System.out.println(product);
        System.out.println(count);
    }
}