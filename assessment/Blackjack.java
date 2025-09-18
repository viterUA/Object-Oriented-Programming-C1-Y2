//Blackjack CA1 Mykhailo Hnylytskyi
/*This program is display card game Blackjack there playing human versus computer
* contains text areas with values, some shuffleDeck methods, generate random value*/

package assessment;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class Blackjack {public static void main(String[] args) {

    int[] deck = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13,
            14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26,
            27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39,
            40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52};

    //declare the array to hold the human player cards
    int[] humanCards = new int[9];
    //declare the array to hold the computer player cards
    int[] computerCards = new int[9];

    int[] shuffledDeck = new int[52];

    int humanCardCount = 2;
    int computerCardCount = 2;
    int cardsDealt = 4;

    boolean gameOn = true;

    //shuffle the deck
   for(int i = 0; i < deck.length; i++){
       boolean[] alreadyPicked = new boolean[52];
       shuffledDeck[i] = (int) (Math.random() * 52 ) +1;

       while(alreadyPicked[shuffledDeck[i]]){
       if((i+1) % 13 == 0) {
           shuffledDeck[i] = (int) (Math.random() * 52) + 1;
           alreadyPicked[shuffledDeck[i]] = true;
       }

       }

   }

    //display the shuffled deck in numeric format
    System.out.println("Shuffled numeric deck values:\n" + Arrays.toString(shuffledDeck));

    //display the mapped deck in rank and suit format
    displayRankAndSuitCards(shuffledDeck);

    //deal the initial hands for the players

    //display the hands in numeric format

    //display the hands in rank and suit format

    while (gameOn) {

        //check for a winner

        //if there was a winner or the game is tied at 20 or 21

        //display the winner and set game loop variable false

        //otherwise

        //ask the human player if they would like to stick

        //validate the human player's choice

        //if the user opted to be dealt another card

        //put in the logic to handle the storing of another card and increment the relevant counters for the human player

        //display the updated hands in rank and suit format

        //check for a winner

        //if there was a winner or the game is tied at 20 or 21,

        //display the winner and set game loop variable false

        //otherwise

        //calculate the values of the human and computer player hands individually

        //if the relevant conditions are met

        //put in the logic to handle the storing of another card and increment the relevant counters for the computer player

        //display the updated hands in rank and suit format

    }
    System.exit(0);
    }


    public static void displayWinner(char winner) {

        if (winner == 'c')
            JOptionPane.showMessageDialog(null, "You are busted! Computer player wins", "Game Over!", JOptionPane.INFORMATION_MESSAGE);
        else if (winner == 'h')
            JOptionPane.showMessageDialog(null, "Computer player is busted! You win", "Game Over!", JOptionPane.INFORMATION_MESSAGE);
        else if (winner == 't')
            JOptionPane.showMessageDialog(null, "Game was tied. Both players had 20 or 21!", "Game Over!", JOptionPane.INFORMATION_MESSAGE);

    }

    //uncomment this method when you have coded the initialiseTextArea() and mapNumericCardToRankAndSuitCard() methods

   public static void displayRankAndSuitHands(int[] humanCards, int[] computerCards) {

        JTextArea textArea = initialiseTextArea();

        textArea.append(String.format("%-18s", "Human Hand:   "));

        for (int i = 0; i < humanCards.length && humanCards[i] != 0; i++) {
            textArea.append(String.format("%-4s", mapNumericCardToRankAndSuitCard(humanCards[i])));
        }

        textArea.append(String.format("\n\n%-18s", "Computer Hand:   "));

        for (int i = 0; i < computerCards.length && computerCards[i] != 0; i++) {
            textArea.append(String.format("%-4s", mapNumericCardToRankAndSuitCard(computerCards[i])));
        }

        JOptionPane.showMessageDialog(null, textArea);
    }

    public static void displayNumericHands(int[] humanCards, int[] computerCards) {

        System.out.println("\n\nHuman Hand:   ");

        for (int i = 0; i < humanCards.length; i++) {
            if (humanCards[i] != 0)
                System.out.print(humanCards[i] + "\t");
        }

        System.out.println("\n\nComputer Hand:   ");

        for (int i = 0; i < humanCards.length; i++) {
            if (computerCards[i] != 0)
                System.out.print(computerCards[i] + "\t");
        }
    }

    public static void displayNumericDeck(int[] shuffledDeck) {

        System.out.println("Shuffled numeric deck values:");

        for (int i = 0; i < shuffledDeck.length; i++)
            System.out.print(shuffledDeck[i] + "  ");
    }

    //uncomment this method when you have coded the initialiseTextArea() and mapNumericCardToRankAndSuitCard() methods

    public static void displayRankAndSuitCards(int[] cards) {

        JTextArea textArea = initialiseTextArea();

        for (int i = 0; i < cards.length; i++) {
            if (cards[i] != 0) {
                textArea.append(String.format("%-4s", mapNumericCardToRankAndSuitCard(cards[i])));

                if ((i + 1) % 13 == 0 && i != cards.length - 1)
                    textArea.append("\n");
            }
        }

        JOptionPane.showMessageDialog(null, textArea);
    }

    public static JTextArea initialiseTextArea(){

        JTextArea textArea = new JTextArea();

        Font textAreaFont = new Font("monospaced", Font.BOLD, 12);

        textArea.setFont(textAreaFont);

        JOptionPane.showMessageDialog(null, textArea);

        return textArea;
    }

    public static int mapNumericCardToRankAndSuitCard(int card){
        String card_to_string = "";
        for(int i = 0; i < card_to_string.length(); i++){
            if(card_to_string.charAt(i) >= 1 && card_to_string.charAt(i) <= 13){
                card_to_string = "♡";
            }else if(card_to_string.charAt(i) >= 14 && card_to_string.charAt(i) <= 26){
                card_to_string = "♢";
            }else if(card_to_string.charAt(i) >= 27 && card_to_string.charAt(i) <= 39){
                card_to_string = "♣";
            }else if(card_to_string.charAt(i) >= 40 && card_to_string.charAt(i) <= 52){
                card_to_string = "♠";
            }
        }

        return card;
    }

    //you can define the rest of the required methods here


}
