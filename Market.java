import java.util.Scanner;
  class Market{
      String name;
       Market(String customerName){
         name=customerName;
       }
     void display(){
         Scanner sc=new Scanner(System.in);
       System.out.println("Customer Name: " +name);
      int[] prices=new int[5];
      int total=0;
     for(int i=0;i<5;i++){
         System.out.println("Enter prices " +(i+1)+" :");
           prices[i]=sc.nextInt();
           total=total+prices[i];
        }
      double av=total/5.0;
      int highest=prices[0];
      int lowest=prices[0];
    for(int i=1;i<5;i++){
         if(prices[i]>highest){
             highest=prices[i];
         }
        if(prices[i]<lowest){
           lowest=prices[i];
        }
       }
     System.out.println("Total : " +total);
     System.out.println("Average : " +av);
     System.out.println("Highest prices : " +highest);
     System.out.println("Lowest prices : " +lowest);
}
    public static void main(String[]args){
       Market m=new Market("Kimmi:");
        m.display();
    }
 }