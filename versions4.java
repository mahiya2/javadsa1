class whatsapp{
  public static void aa(){
      System.out.println("chatting");
      dd();
  }
  public static void bb(){
      System.out.println("calls");
      aa();
  }
  public static void cc(){
      System.out.println("status");
      bb();
  }
  public static void dd(){
      System.out.println("meta ai");
      cc();
  }
}
class versions4{
    public static void main(String args[]){
        whatsapp wp=new whatsapp();
        wp.aa();
    }
}
