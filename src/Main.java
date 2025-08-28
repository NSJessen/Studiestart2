import java.sql.SQLOutput;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("Hvad hedder du?");
        String name = input.nextLine();
        //System.out.println("Mit navn er " + name);
        System.out.println("Dit efternavn?");
        String lastname = input.nextLine();
        System.out.println();
        System.out.println("Dit Fornavn er " + name + " Dit Efternavn er " + lastname);


    }
}