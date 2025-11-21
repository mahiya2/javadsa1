class fibonacci{
    public static void main(String args[]){
        int a=0;
        int b=1;
        int temp;
        for(int i=1;i<=50;i++){
            temp=a+b;
            a=b;
            b=temp;
            System.out.println(" "+ temp );
        }
    }
}