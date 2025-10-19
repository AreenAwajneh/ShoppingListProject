import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        String[] item = new String[5];
        int count =0;
            
       //Ask user how many items they want to enter 
        while (true) {
            System.out.println("Enter how many items you want to buy (1-5): ");
             count =input.nextInt();
             input.nextLine();
        
            if (count<5 && count>1) {
            break;
            }
            else{
            System.out.println("Invalid number! Please enter between 1 and 5.");
               }
        }
         //Enter each item 
        for(int i =0;i<count;i++){
         System.out.println(" Item " + (i+1) + ":");
          item[i] =input.nextLine();         
        }
        //print shopping list 
        System.out.println("Your Shopping List:");
        for(int i=0 ;i<count;i++){
            System.out.println(" - "+ item[i]);
        }

         System.out.println(" Total items: "+ count);

          input.close();

    }
}