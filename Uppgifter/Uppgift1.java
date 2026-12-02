package Uppgifter;

public class Uppgift1 {

    public static void main(String[] args){

        //black: 0
        //brown: 1
        //red: 2
        //orange: 3
        //yellow: 4
        //green: 5
        //blue: 6
        //violet: 7
        //grey: 8
        //white: 9

        //Väljer att man som användare behöver ändra de hårdkodade värderna här:

        System.out.println("Here you can calculate the ohms of a resistor based on it's colours!");

        int numberOfColours = 3; //Programmet är gjord för 3 färger.
        int totalOhms;
        String firstColour = "black";
        String secondColour = "x";
        String thirdColour = "x";

        //Kan jag göra detta i en metod eller loop för att göra det mer kompakt?
        if (firstColour == "black"){
            System.out.println("You have no resistance!");
        } else if (firstColour = "brown"){
            int firstNumber = 1;
        } else if (firstColour = "red") {
            int firstNumber = 2;
        }else if (firstColour = "orange") {
            int firstNumber = 3;
        }else if (firstColour = "yellow") {
            int firstNumber = 4;
        }else if (firstColour = "green") {
            int firstNumber = 5;
        }else if (firstColour = "blue") {
            int firstNumber = 6;
        }else if (firstColour = "violet") {
            int firstNumber = 7;
        }else if (firstColour = "grey") {
            int firstNumber = 8;
        }else if (firstColour = "white") {
            int firstNumber = 9;
        }else{
            System.out.println("You didn't write an okay colour");
        }



    }



}
