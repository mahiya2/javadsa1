import java.util.Scanner;
class oneto50prime{
    public static void main(String args[]){
        //Scanner sc=new Scanner(System.in);
        //int a=sc.nextInt();
        for(int j=1;j<=50;j++){
            int num=j;
            int count=0;
            for(int i=2;i<=num/2;i++){
                if(num%i==0){
                    count++;
                }
            }
            if(count==0){
                System.out.println(num);
            }
        }
    }
}