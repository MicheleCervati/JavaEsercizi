import java.io.Console;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;



public class TestGame{

    public static void main(String[] args) {

        System.out.println("Welcome to test game");

        Game gioco = new Game(5);

        System.out.println(gioco.getDeposito());
        gioco.getDeposito();
    }

    
}