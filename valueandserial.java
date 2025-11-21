import java.util.Scanner;
class primewithserialnum{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int value=sc.nextInt()
        int sln=1;
        for(int j=2;j<=50;j++){
            int num=j;
            int count=0;
            for(int i=2;i<=num/2;i++){
                if(num%i==0){
                    count++;
                }
            }
                if(value==j){
                System.out.println(sln+")"+num);
                 } 
            sln++;
            }
        }
    }
