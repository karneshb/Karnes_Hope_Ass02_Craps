import java.util.Random;
import java.util.Scanner;
public class Craps {
    void main() {
        Random rnd = new Random();
        Scanner in = new Scanner(System.in);
        String strContinue = "";
        String strTrash = "";
        boolean userContinue = true;
        boolean validContinue = false;

        //game component
        do {
            int intDie1 = rnd.nextInt(6) + 1;
            int intDie2 = rnd.nextInt(6) + 1;
            System.out.println("Roll 1 is:" + intDie1);
            System.out.println("Roll 2 is:"+ intDie2);
            int intCrapsRoll = intDie1 + intDie2;
            System.out.println("Your total craps roll is: " + intCrapsRoll);

            //craps
            if (intCrapsRoll == 2 || intCrapsRoll == 3 || intCrapsRoll == 12) {
                System.out.println("You crapped out with a " + intCrapsRoll + "!");
            }
            //win
            else if (intCrapsRoll == 7 || intCrapsRoll == 11) {
                System.out.println("You got a natural " + intCrapsRoll + "! You win!");
            }
            //try for the point
            else {
                //try for point
                System.out.println("You moved on to the point with a " + intCrapsRoll + "!");
                intDie1 = rnd.nextInt(6) + 1;
                intDie2 = rnd.nextInt(6) + 1;
                int intForWin = intDie1 + intDie2;
                //won
                do{
                    intDie1 = rnd.nextInt(6) + 1;
                    intDie2 = rnd.nextInt(6) + 1;
                    intForWin = intDie1 + intDie2;
                    System.out.println("You rolled a " +intForWin);
                }while (intForWin != intCrapsRoll && intForWin != 7);

                if(intForWin == 7){
                    System.out.println("Sorry, but you lost with a 7 in the point.");
                }
                else{
                    System.out.println("Congrats you win with a " +intCrapsRoll +"!");
                }
            }

            //play again
            do {
                System.out.println("Would you like to continue? Y/N");
                if (in.hasNext()) {
                    strContinue = in.next();
                    in.nextLine();
                    if (strContinue.equalsIgnoreCase("Y")) {
                        userContinue = true;
                        validContinue = true;
                    } else if (strContinue.equalsIgnoreCase("N")) {
                        userContinue = false;
                        validContinue = true;
                    } else {
                        strTrash = strContinue;
                        System.out.println("You entered: " + strTrash);
                        System.out.println("Please run the program again with a valid option!");
                    }
                }
            } while (validContinue == false);
        } while (userContinue == true);
    }
}
