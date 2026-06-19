//Name: Dominique Wigginton 
//Date: 6/10/2026
//Program: Branches
//Program Description: Simulate playing one hand in the card game of War
//Inputs: I don't believe there are any inputs
//Outputs: A game between player 1 and 2 and who wins

/* this is going to be a game of War between two players the constants should be the players
Then we need to have random numbers represent the cards up to 52
*/
import java.util.Random;
import java.util.Scanner;

public class Branches_PP_Wigginton {

    public static void main (String [] args){
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

    // We need to create constants for the players and then generate random numbers for the cards
    // Declaing how 
        final String PLAYER1;
        final String PLAYER2;
                        

    //these will be letters so they MUST be strings because I can't convert
        String player1Suit;
        String player2Suit;
    
    //need name input for player 1 and then print it out
        System.out.println("Enter name for Player 1: ");   
        PLAYER1 = scanner.next();
        
    //Just gonna name player 2 the computer
        
        PLAYER2 = "The Computer";
                                                 
    //we need to determind Kings, Queens, Jacks, and Aces for each player
        
        
        final String player1LetterCard;
        final String player2LetterCard;
                                                                         //player 1
        // generates a random number between 1 and 13 for player 1
        int player1CardNumber = random.nextInt (13) + 1;       
        int player1SuitNumber = random.nextInt (4);
                   
        if (player1CardNumber == 1){
            player1LetterCard = "Ace";
        } else if (player1CardNumber == 11){
            player1LetterCard = "Jack";
        } else if (player1CardNumber == 12){
            player1LetterCard = "Queen";
        } else if (player1CardNumber == 13){
            player1LetterCard = "King";
            }
        else {
            player1LetterCard = " ";
        }
         
    //Generates random number which translates to suit for player 1 
          
          if (player1SuitNumber == 0){
            player1Suit = " of Hearts";
        } else if (player1SuitNumber == 1){
           player1Suit = " of Diamonds";
        } else if (player1SuitNumber == 2){
           player1Suit = " of Clubs";
        } else if (player1SuitNumber == 3){
           player1Suit = " of Spades";
        } else {
           player1Suit = " ";
        }
        
        if (player1CardNumber == 1) {
            player1CardNumber = 14;
        } else {
            player1CardNumber = player1CardNumber;
        }
      
                                                                              //player 2   
    // generates a random number between 1 and 13 for player 2
        
        int player2SuitNumber = random.nextInt (4);
        int player2CardNumber = random.nextInt (13) + 1; 
        
    //Generates the letter card for player 2 based on the random number generated for the card number
        
        if (player2CardNumber == 14){
            player2LetterCard = "Ace";
        } else if (player2CardNumber == 11){
            player2LetterCard = "Jack";
        } else if (player2CardNumber == 12){
            player2LetterCard = "Queen";
        } else {
            player2LetterCard = "King";
        } 
        
    //Generates random number which translates to suit for player 2 
        
        if(player2SuitNumber == 0){
           player2Suit = " of Hearts";
        } else if (player2SuitNumber == 1){
           player2Suit = " of Diamonds";
        } else if (player2SuitNumber == 2){
           player2Suit = " of Clubs";
        } else {
           player2Suit = " of Spades";
        }              
                                                 
    //NEEDS THIS!!!! If player rolls 1 then changes the value to 14 to then beat out 2 - 13 because 1 is an ACE
  
        if (player2CardNumber == 1) {
            player2CardNumber = 14;
        } 
        else {
            player2CardNumber = player2CardNumber;
        }
                        
    // Keep re-rolling Player 2's card if it matches Player 1's exact card and suit had instance of matching 
        
        if (player2CardNumber == player1CardNumber && player2SuitNumber == player1SuitNumber) {
            player2CardNumber = random.nextInt(13) + 1;
            player2SuitNumber = random.nextInt(4);
                    
            // If the seed forces the exact same duplicate AGAIN, re-roll a second time
            if (player2CardNumber == player1CardNumber && player2SuitNumber == player1SuitNumber) {
               player2CardNumber = random.nextInt(13) + 1;
               player2SuitNumber = random.nextInt(4);
            }
            else {
                 System.out.println("drawing again");               
            }
        }    
        else {
            System.out.println("drawing again");
        }

// I need to make sure the number of the card is a face card that it doesn't print the number
         
        if (player1CardNumber < 11){
            System.out.println(PLAYER1 + " drew a " + player1CardNumber + player1Suit);
        }
        
        else {
           System.out.println(PLAYER1 + " drew a " + player1LetterCard + player1Suit);
        } 
        
        //this is for player two
               
        if (player2CardNumber < 11){
            System.out.println(PLAYER2 + " drew a " + player2CardNumber + player2Suit);
        }
                 
//need to show/print what each player drew
        else {
            System.out.println(PLAYER2 + " drew a " + player2LetterCard + player2Suit);
        }
               

// Now we need to determine the value of the card for each player and print it out
        if(player1CardNumber > player2CardNumber){
            System.out.println( PLAYER1 + " wins!");
        } 
        else if (player2CardNumber > player1CardNumber){
            System.out.println(PLAYER2 + " wins!");
        } else {
            System.out.println("It's a tie!");
        }
    }
}

