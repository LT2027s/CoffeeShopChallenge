import java.util.Scanner;

public class CoffeeShopChallenge {
    public static void main(String[] args){
        double coffeePrice = 2.1;
        double teaPrice = 1.6;
        double pasteryPrice= 2.75;
        double vat = 1.21;
        double serviceFee = 1.3;
        double studentCode= 0.1;

        Scanner myObj = new Scanner(System.in);  
        
        System.out.println("How many coffees did you order?");
        int coffee = myObj.nextInt();  
        
        System.out.println("How many teas did you order?");
        int tea = myObj.nextInt();
        
        System.out.println("How many pasteries did you order?");
        int pastery = myObj.nextInt();
        
        myObj.nextLine(); //Cleans the slate
       
        double subtotal = (coffee*coffeePrice+tea*teaPrice+pastery*pasteryPrice);
        
        
        System.out.println("Do you have a coupon code? ");
        String doYou = myObj.nextLine();   

        if (doYou.equalsIgnoreCase("yes")) {
            System.out.println("Enter coupon code: ");
            String coupon = myObj.nextLine();
    
                if (coupon.equals("STUDENT10")){
                    subtotal = (subtotal - subtotal * studentCode); 
                 } else {
                    System.out.println("The coupon \"" + coupon + "\" does not exist.");
    }
}

        myObj.close();
        double totalPriceAfterTax = (subtotal* serviceFee* vat*100);
        int totalPriceRounded = (int)(totalPriceAfterTax+0.5);
        double totalPriceFinal = ((totalPriceRounded)/100.0);
        System.out.printf("Your total is %.2f$" , totalPriceFinal);

                             

    }
}
