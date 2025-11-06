//shortcut notes
//control + scroll --> view size
//

import java.util.Scanner;

public class Main {

    //PRETZEL final initializers
    public static final String ITEM1 = "Original Pretzel";
    public static final double ITEM1_PRICE_RG = 7.67;
    public static final double ITEM1_PRICE_LG = 8.72;
    //MINI DOGS final initializers
    public static final String ITEM2 = "Mini Dog";
    public static final double ITEM2_PRICE_RG = 8.42;
    public static final double ITEM2_PRICE_LG = 13.20;
    //Mozz
    public static final String ITEM3 = "Mozzarella Stuffed";
    public static final double ITEM3_PRICE_RG = 8.39;
    public static final double ITEM3_PRICE_LG = 10.75;
    //lemonade
    public static final String ITEM4 = "Lemonade";
    public static final double ITEM4_PRICE_RG = 4.58;
    public static final double ITEM4_PRICE_LG = 5.14;
    //smoothie
    public static final String ITEM5 = "Smoothie";
    public static final double ITEM5_PRICE_RG = 8.39;
    //no large but we'll cross that bridge when we get there
    //softdrink
    public static final String ITEM6 = "Soft Drink";
    public static final double ITEM6_PRICE_RG = 2.50;
    public static final double ITEM6_PRICE_LG = 3.19;
    //bottled water
    public static final String ITEM7 = "Bottled Water";
    public static final double ITEM7_PRICE_RG = 2.45;

    //displays the menu and enter your choice
    public static void showMenu() {
        System.out.println("----------------------->   Menu   <-----------------------");
        System.out.printf("    1. %-28sRG $%.2f  LG $%.2f\n", ITEM1, ITEM1_PRICE_RG, ITEM1_PRICE_LG);
        System.out.printf("    2. %-28sRG $%.2f  LG $%.2f\n", ITEM2, ITEM2_PRICE_RG, ITEM2_PRICE_LG);
        System.out.printf("    3. %-28sRG $%.2f  LG $%.2f\n", ITEM3, ITEM3_PRICE_RG, ITEM3_PRICE_LG);
        System.out.printf("    4. %-28sRG $%.2f  LG $%.2f\n", ITEM4, ITEM4_PRICE_RG, ITEM4_PRICE_LG);
        System.out.printf("    5. %-28s$%.2f\n", ITEM5, ITEM5_PRICE_RG);
        System.out.printf("    6. %-28sRG $%.2f  LG $%.2f\n", ITEM6, ITEM6_PRICE_RG, ITEM6_PRICE_LG);
        System.out.printf("    7. %-28s$%.2f\n", ITEM7, ITEM7_PRICE_RG);
        System.out.println("----------------------------------------------------------");
        System.out.println("Enter your choice (1 - 7): ");
        System.out.println("");
    }

    //displays the mainmenu
    public static void showMainMenu() {
        System.out.println("""
                           ----------------------------------------------------------
                           |               Fresh Twist Ordering System              |
                           ----------------------------------------------------------
                           | Please choose from the following menu:                 |
                           |     1. Place a food order                              |
                           |     2. Nutritional Information                         |
                           |     3. Exit the Ordering System                        |
                           ----------------------------------------------------------""");
        System.out.print("> Enter your choice: \n");
        System.out.println("");
    }

    //repeatedly call the ShowMainMenu() method, and will scan the correct choice from the user. 
    public static int readAndVerifyMain(Scanner in) {
        String choiceMain;

        //show main menu
        while (true) {
            showMainMenu();
            choiceMain = in.nextLine();

            //if choices equal 1 2 or 3 then return the choice as a int
            if (choiceMain.equals("1") || choiceMain.equals("2") || choiceMain.equals("3")) {
                return Integer.parseInt(choiceMain);
            }
            else {
                //error message
                System.out.println("*You entered an invalid option. Please try again.");
                System.out.println("");
            }

        }
    }

    //print menu of fooditems and ask the user to make their selection. read input and check if betweej 1-7 inc.
    public static int readAndVerifyFoodChoice(Scanner in) {
        String choiceFood;
        //while(true) to repeat it if an invalid input is put
        while (true) {
            choiceFood = in.nextLine();

            //choices and then returns choice as int
            if (choiceFood.equals("1") || choiceFood.equals("2") || choiceFood.equals("3") || choiceFood.equals("4") || choiceFood.equals("5") || choiceFood.equals("6") || choiceFood.equals("7")) {
                return Integer.parseInt(choiceFood);
            }
            else {
                System.out.println("*You entered an invalid option. Please try again.");
                System.out.println("");
                showMenu();
            }
        }
    }

    //verifies if the uses wants another item and returns a boolean
    public static boolean readAndVerifyYesNo(Scanner in) {

        while (true) {
            String ynChoice = in.nextLine();

            if (ynChoice.equalsIgnoreCase("Y")) {
                return true;
            }
            else if (ynChoice.equalsIgnoreCase("N")) {
                return false;
            }
            else {
                System.out.println("*You entered an invalid option. Please try again.");
                System.out.println("Would you like another item (Y/N): ");
                System.out.println("");
            }
        }
    }

    //the entire food order everything happens in here
    public static void foodOrder(Scanner in, int orderNum) {
        String itemsOrdered = "";
        String saucesOrdered = "";
        String smoothieFlavor = "";
        String sodaSize = "";
        String sodaFlavor = "";
        double subtotal = 0;
        int numItems = 0;
        //do while loop to do then main stuff of the foodorder method
        do {
            //used for printing itemsOrdered
            String print = "";
            showMenu();
            //choosing what food is wanted
            int choiceFood = readAndVerifyFoodChoice(in);
            //see if it needs a size

            if (choiceFood == 1 || choiceFood == 2 || choiceFood == 3 || choiceFood == 4) {
                System.out.println("What size would you like (reg or large)? ");
                System.out.println("");
                //does need a size reg
                if (readAndVerifySize(in).equalsIgnoreCase("reg")) {
                    if (choiceFood == 1) {
                        numItems++;
                        print += ITEM1 + " (Reg)";
                        itemsOrdered += String.format("+    %d. %-38s$%6.2f    +\n", numItems, print, ITEM1_PRICE_RG);
                        subtotal += ITEM1_PRICE_RG;

                    }
                    else if (choiceFood == 2) {
                        numItems++;
                        print += ITEM2 + " (Reg)";
                        itemsOrdered += String.format("+    %d. %-38s$%6.2f    +\n", numItems, print, ITEM2_PRICE_RG);
                        subtotal += ITEM2_PRICE_RG;
                    }
                    else if (choiceFood == 3) {
                        numItems++;
                        print += ITEM3 + " (Reg)";
                        itemsOrdered += String.format("+    %d. %-38s$%6.2f    +\n", numItems, print, ITEM3_PRICE_RG);
                        subtotal += ITEM3_PRICE_RG;
                    }
                    else if (choiceFood == 4) {
                        numItems++;
                        print += ITEM4 + " (Reg)";
                        itemsOrdered += String.format("+    %d. %-38s$%6.2f    +\n", numItems, print, ITEM4_PRICE_RG);
                        subtotal += ITEM4_PRICE_RG;
                    }
                    else if (choiceFood == 6) {
                        numItems++;
                        sodaSize += " (Reg)";
                        subtotal += ITEM6_PRICE_RG;
                    }
                }

                //does need a size large
                else {
                    if (choiceFood == 1) {
                        numItems++;
                        print += ITEM1 + " (Large)";
                        itemsOrdered += String.format("+    %d. %-38s$%6.2f    +\n", numItems, print, ITEM1_PRICE_LG);
                        subtotal += ITEM1_PRICE_LG;
                    }
                    else if (choiceFood == 2) {
                        numItems++;
                        print += ITEM2 + " (Large)";
                        itemsOrdered += String.format("+    %d. %-38s$%6.2f    +\n", numItems, print, ITEM2_PRICE_LG);
                        subtotal += ITEM2_PRICE_LG;
                    }
                    else if (choiceFood == 3) {
                        numItems++;
                        print += ITEM3 + " (Large)";
                        itemsOrdered += String.format("+    %d. %-38s$%6.2f    +\n", numItems, print, ITEM3_PRICE_LG);
                        subtotal += ITEM3_PRICE_LG;
                    }
                    else if (choiceFood == 4) {
                        numItems++;
                        print += ITEM4 + " (Large)";
                        itemsOrdered += String.format("+    %d. %-38s$%6.2f    +\n", numItems, print, ITEM4_PRICE_LG);
                        subtotal += ITEM4_PRICE_LG;
                    }
                    else if (choiceFood == 6) {
                        numItems++;
                        sodaSize += " (Large)";
                        subtotal += ITEM6_PRICE_LG;

                    }
                }

            }
            //doesn't need a size
            else {
                if (choiceFood == 7) {
                    numItems++;
                    print += ITEM7;
                    itemsOrdered += String.format("+    %d. %-38s$%6.2f    +\n", numItems, print, ITEM7_PRICE_RG);
                    subtotal += ITEM7_PRICE_RG;

                }
            }

            //sauce choices
            while (true) {
                double price = 0.99;
                if (choiceFood == 1 || choiceFood == 2 || choiceFood == 3) {

                    showSauce();
                    String boop = readAndVerifySauce(in);
                    if (boop.equalsIgnoreCase("c")) {
                        break;
                    }
                    else {
                        if (boop.equalsIgnoreCase("1")) {
                            //itemsOrdered += String.format("+    %d. %-38s$%6.2f    +\n", numItems, print, ITEM7_PRICE_RG);
                            String sauce = "Sauce: Chedder Cheese";
                            itemsOrdered += String.format("+       *%-37s$%6.2f    +\n", sauce, price);
                            subtotal += 0.99;
                        }
                        else if (boop.equalsIgnoreCase("2")) {
                            String sauce = "Sauce: Cream Cheese";
                            itemsOrdered += String.format("+       *%-37s$%6.2f    +\n", sauce, price);
                            subtotal += 0.99;
                        }
                        else if (boop.equalsIgnoreCase("3")) {
                            String sauce = "Sauce: Vanilla Glaze";
                            itemsOrdered += String.format("+       *%-37s$%6.2f    +\n", sauce, price);
                            subtotal += 0.99;
                        }
                        else if (boop.equalsIgnoreCase("4")) {
                            String sauce = "Sauce: Caramel";
                            itemsOrdered += String.format("+       *%-37s$%6.2f    +\n", sauce, price);
                            subtotal += 0.99;
                        }
                        else {
                            if (boop.equalsIgnoreCase("5")) {
                                String sauce = "Sauce: Pizza";
                                itemsOrdered += String.format("+       *%-37s$%6.2f    +\n", sauce, price);
                                subtotal += 0.99;
                            }
                        }
                    }

                }
                //choose what flavor the user wants
                else if (choiceFood == 5) {
                    System.out.println("What flavor smoothie would you like? ");
                    System.out.println("    1. Strawberry");
                    System.out.println("    2. Strawberry Banana");
                    System.out.println("    3. Mango");
                    System.out.println("Enter your selection (1, 2, or 3): ");
                    System.out.println("");

                    String smoothie = readAndVerifyFlavor(in);
                    if (smoothie.equalsIgnoreCase("1")) {
                        numItems++;
                        print += ITEM5 + "(Strawberry)";
                        itemsOrdered += String.format("+    %d. %-38s$%6.2f    +\n", numItems, print, ITEM5_PRICE_RG);
                        subtotal += ITEM5_PRICE_RG;
                        break;
                    }
                    else if (smoothie.equalsIgnoreCase("2")) {
                        numItems++;
                        print += ITEM5 + "(Strawberry Banana)";
                        itemsOrdered += String.format("+    %d. %-38s$%6.2f    +\n", numItems, print, ITEM5_PRICE_RG);
                        subtotal += ITEM5_PRICE_RG;
                        break;
                    }
                    else {
                        if (smoothie.equalsIgnoreCase("3")) {
                            numItems++;
                            print += ITEM5 + "(Mango)";
                            itemsOrdered += String.format("+    %d. %-38s$%6.2f    +\n", numItems, print, ITEM5_PRICE_RG);
                            subtotal += ITEM5_PRICE_RG;
                            break;
                        }
                    }

                }
                //chooses what flavor of soda the user wants
                if (choiceFood == 6) {
                    System.out.println("Which soft drink would you like? ");
                    System.out.println("    1. Coke");
                    System.out.println("    2. Diet Coke");
                    System.out.println("    3. Sprite");
                    System.out.println("Enter your selection (1, 2, or 3): ");
                    System.out.println("");
                    String soda = readAndVerifySoda(in);
                    //coke
                    if (soda.equalsIgnoreCase("1")) {
                        System.out.println("What size would you like (reg or large)? ");
                        System.out.println("");
                        //does need a size reg
                        if (readAndVerifySize(in).equalsIgnoreCase("reg")) {
                            numItems++;
                            print += ITEM6 + " (Coke Reg)";
                            itemsOrdered += String.format("+    %d. %-38s$%6.2f    +\n", numItems, print, ITEM6_PRICE_RG);
                            subtotal += ITEM6_PRICE_RG;
                            break;
                        }
                        else {

                            numItems++;
                            print += ITEM6 + " (Coke Large)";
                            itemsOrdered += String.format("+    %d. %-38s$%6.2f    +\n", numItems, print, ITEM6_PRICE_LG);
                            subtotal += ITEM6_PRICE_LG;
                            break;

                        }
                    }
                    //diet coke
                    else if (soda.equalsIgnoreCase("2")) {
                        System.out.println("What size would you like (reg or large)? ");
                        System.out.println("");
                        //does need a size reg
                        if (readAndVerifySize(in).equalsIgnoreCase("reg")) {
                            numItems++;
                            print += ITEM6 + " (Diet Coke Reg)";
                            itemsOrdered += String.format("+    %d. %-38s$%6.2f    +\n", numItems, print, ITEM6_PRICE_RG);
                            subtotal += ITEM6_PRICE_RG;
                            break;
                        }
                        else {
                            numItems++;
                            print += ITEM6 + " (Diet Coke Large)";
                            itemsOrdered += String.format("+    %d. %-38s$%6.2f    +\n", numItems, print, ITEM6_PRICE_LG);
                            subtotal += ITEM6_PRICE_LG;
                            break;
                        }
                    }
                    //sprite
                    else {
                        if (soda.equalsIgnoreCase("3")) {
                            System.out.println("What size would you like (reg or large)? ");
                            System.out.println("");
                            //does need a size reg
                            if (readAndVerifySize(in).equalsIgnoreCase("reg")) {
                                numItems++;
                                print += ITEM6 + " (Sprite Reg)";
                                itemsOrdered += String.format("+    %d. %-38s$%6.2f    +\n", numItems, print, ITEM6_PRICE_RG);
                                subtotal += ITEM6_PRICE_RG;
                                break;
                            }
                            else {

                                numItems++;
                                print += ITEM6 + " (Sprite Large)";
                                itemsOrdered += String.format("+    %d. %-38s$%6.2f    +\n", numItems, print, ITEM6_PRICE_LG);
                                subtotal += ITEM6_PRICE_LG;
                                break;

                            }
                        }
                    }
                    //doesnt have flavor or sauce
                }
                else {
                    if (choiceFood == 4 || choiceFood == 7) {
                        break;
                    }
                }
            }

            System.out.println("Would you like another item (Y/N): ");
            System.out.println("");
            //end the do part of the loop
        } while (readAndVerifyYesNo(in)
                == true);
        //prints the discount program prompt
        System.out.println("Florida Southern College Discount Program:");
        System.out.println("    Enter \"s\" for Student or \"f\" for Faculty/Staff.");
        System.out.println("Enter your choice: ");
        System.out.println("");
        char discount = readAndVerifyDiscountType(in);
        printReceipt(itemsOrdered, numItems, subtotal, discount, orderNum);
        orderNum++;
    }

    //most readAndVerifyMethods
    //verifies the size of items
    public static String readAndVerifySize(Scanner in) {
        String sizeChoice;

        while (true) {
            sizeChoice = in.nextLine();
            if (sizeChoice.equalsIgnoreCase("reg") || sizeChoice.equalsIgnoreCase("large")) {
                return sizeChoice;
            }
            else {
                System.out.println("*You entered an invalid option. Please try again.");
                System.out.println("");
                System.out.println("What size would you like (reg or large)? ");
                System.out.println("");

            }
        }

    }

    //verifies a correct input for a flavor 
    public static String readAndVerifyFlavor(Scanner in) {
        String choiceFlavor;

        while (true) {
            choiceFlavor = in.nextLine();

            if (choiceFlavor.equalsIgnoreCase("1") || choiceFlavor.equalsIgnoreCase("2") || choiceFlavor.equalsIgnoreCase("3")) {
                return choiceFlavor;
            }
            else {
                System.out.println("*You entered an invalid option. Please try again.");
                System.out.println("What flavor smoothie would you like? ");
                System.out.println("    1. Strawberry");
                System.out.println("    2. Strawberry Banana");
                System.out.println("    3. Mango");
                System.out.println("Enter your selection (1, 2, or 3): ");
                System.out.println("");
            }
        }
    }

    //verifies a correct input for a soda
    public static String readAndVerifySoda(Scanner in) {
        String sodaFlavor;

        while (true) {
            sodaFlavor = in.nextLine();

            if (sodaFlavor.equalsIgnoreCase("1") || sodaFlavor.equalsIgnoreCase("2") || sodaFlavor.equalsIgnoreCase("3")) {
                return sodaFlavor;
            }
            else {
                System.out.println("*You entered an invalid option. Please try again.");
                System.out.println("");
                System.out.println("Which soft drink would you like? ");
                System.out.println("    1. Coke");
                System.out.println("    2. Diet Coke");
                System.out.println("    3. Sprite");
                System.out.println("Enter your selection (1, 2, or 3): ");
                System.out.println("");
            }

        }
    }

    //verfies a correct input for a sauce
    public static String readAndVerifySauce(Scanner in) {
        String sauce;

        while (true) {
            sauce = in.nextLine();

            if (sauce.equalsIgnoreCase("c") || sauce.equalsIgnoreCase("1") || sauce.equalsIgnoreCase("2") || sauce.equalsIgnoreCase("3") || sauce.equalsIgnoreCase("4") || sauce.equalsIgnoreCase("5")) {
                return sauce;
            }
            else {
                System.out.println("*You entered an invalid option. Please try again.");
                System.out.println("");
                showSauce();
            }
        }

    }
//verifies a correct input for discount type

    public static char readAndVerifyDiscountType(Scanner in) {
        String discountType;

        while (true) {
            discountType = in.nextLine();

            if (discountType.equalsIgnoreCase("S") || discountType.equalsIgnoreCase("F")) {
                return discountType.charAt(0);
            }
            else {
                System.out.println("*You entered an invalid option. Please try again.");
                System.out.println("");
                System.out.println("Florida Southern College Discount Program:");
                System.out.println("    Enter \"s\" for Student or \"f\" for Faculty/Staff.");
                System.out.println("Enter your choice: ");
                System.out.println("");
            }
        }

    }
//displays the sauce menu

    public static void showSauce() {
        System.out.println("   SAUCE IT UP!");
        System.out.println("      1. Chedder Cheese     $0.99");
        System.out.println("      2. Cream Cheese       $0.99");
        System.out.println("      3. Vanilla Glaze      $0.99");
        System.out.println("      4. Caramel            $0.99");
        System.out.println("      5. Pizza              $0.99");
        System.out.println("");
        System.out.println("   You can choose multiple sauces or none.");
        System.out.println("");
        System.out.println("   Enter the number of your selection (1 - 5) or\n   press the \"c\" key to continue with your order.\n");
        System.out.println("   Enter your selection: \n");
    }
//prints the receipt in format

    public static void printReceipt(String itemsOrdered, int numItems, double subtotal, char discount, int orderNum) {
        double discountAmount;
        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
        System.out.printf("+    Order Number %d %35s\n", orderNum, "+");
        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
        //items ordered
        System.out.printf(itemsOrdered);
        System.out.println("+    ------------------------------------------------    + ");
        System.out.printf("+    %-41s$%6.2f    +\n", "Subtotal:", subtotal);
        if (discount == 's') {
            discountAmount = Math.round(subtotal * .4 * 100) / 100.0;
            System.out.printf("+    %-41s$%6.2f    +\n", "Student Discount:", discountAmount);

        }
        else {
            discountAmount = Math.round(subtotal * .3 * 100) / 100.0;
            System.out.printf("+    %-41s$%6.2f    +\n", "Faculty/Staff Discount:", discountAmount);

        }
        //itemsOrdered += String.format("+    %d. %-38s$%6.2f    +\n", numItems, print, ITEM6_PRICE_RG);

        System.out.println("+    ------------------------------------------------    +");
        double result = subtotal - discountAmount;
        System.out.printf("+    %-41s$%6.2f    +\n", "Total:", result);
        System.out.println("+    ------------------------------------------------    +");
        System.out.println("+                                                        +");
        System.out.printf("+         Your order will be ready in %d minutes.         +\n", numItems);
        System.out.println("+               Thank you for your order!                +");
        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
        System.out.println("");

    }
//displays the nutritional info

    public static void printNutritionalInfo() {
        System.out.println("""
                           ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
                           +---------------> Nutritional Information <--------------+
                           ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
                           +                                                        +
                           +    1. Original Pretzel          640 - 1070 calories    +
                           +    2. Mini Dog                   430 - 870 calories    +
                           +    3. Mozzarella Stuffed         470 - 930 calories    +
                           +    4. Lemonade                   140 - 230 calories    +
                           +    5. Smoothie                   440 - 460 calories    +
                           +    6. Soft Drink                   0 - 280 calories    +
                           +    7. Bottled Water                      0 calories    +
                           +                                                        +
                           ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++""");

    }
//main

    public static void main(String[] args) {
        int orderNum = 1773;
        Scanner in = new Scanner(System.in);
        while (true) {
            int choice = readAndVerifyMain(in);
            //goes through with a food order
            if (choice == 1) {
                foodOrder(in, orderNum);
                orderNum++;
            }
            //shows the nutritional info
            else if (choice == 2) {
                printNutritionalInfo();
            }
            //leaves the ordering interface
            else {
                if (choice == 3) {
                    System.out.println("-----------------Exit the Ordering System-----------------");
                    System.out.println("Goodbye.");
                    System.out.println("");
                    //ends
                    break;
                }
            }

        }

    }
}
