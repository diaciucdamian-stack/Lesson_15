import java.util.ArrayList;
import java.util.List;
import java.util.HashSet;
import java.util.Set;
import java.util.HashMap;
import java.util.Map;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/* abstract class Vehicle {
    abstract void move(); // metoda abstracta
    void fuelUp(){ //metoda concreta
        System.out.println("Refueling vehicle...");
    };
}

class Car extends Vehicle {
    @Override
    void move() {
        System.out.println("The car drives on the road");
    }
}

class Airplane extends Vehicle {
    @Override
    void move() {
        System.out.println("The airplane flies in the sky");
    }
}



interface Payment {
    void ProcessPayment(double amount);
}

class CashPayment implements Payment {
    @Override
    public void ProcessPayment(double amount) {
        System.out.println("Paid " + amount + " in cash.");
    }
}

class CardPayment implements Payment {
    @Override
    public void ProcessPayment(double amount) {
        System.out.println("Paid " + amount + " in card.");
    }
}

 */



public class Main {
    /*public static void readFile() throws FileNotFoundException {
        File file = new File("data.txt");
        Scanner scanner = new Scanner(file);


    }

     */

    public static void main(String[] args) {

        /*try {
            readFile();
        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
        }

         */

//creeaza un dictionar in Map cu tematica branduri de telefoana evidetiind al doilea element

        Map<Integer, String> Telefoane = new HashMap<>();
        Telefoane.put(1, "iPhone");
        Telefoane.put(2, "Samsung");
        Telefoane.put(3, "Xiaomi");
        Telefoane.put(4, "Oppo");
        Telefoane.put(5, "Motorola");

        System.out.println("Telefonul 2: " + Telefoane.get(2));

        /*Vehicle v1 = new Car();
        Vehicle v2 = new Airplane();

        v1.move();
        v1.fuelUp();
        v2.move();


        Payment p1 = new CashPayment();
        Payment p2 = new CardPayment();

        p1.ProcessPayment(1000);
        p2.ProcessPayment(450);



        List<String> fructe = new ArrayList<>(); // listele pastreaza elementele in ordine, permit dublicarea valorilor si accesarea elementelor se face prin index

        fructe.add("Banane");
        fructe.add("Mere");
        fructe.add("Victor");
        fructe.add("Orange");

        System.out.println(fructe);
        System.out.println("Al doilea fruct: " + fructe.get(1));



        Set<String> cities = new HashSet<>(); //seturile permit doar elemente unice(nu se repeta) seturile nu garanteaza ordinea
        cities.add("London");
        cities.add("Amsterdam");
        cities.add("Chisinau");
        cities.add("Paris");
        System.out.println(cities);



        Map<Integer, String> students = new HashMap<>(); //mapurile retin perechile cheie-valoare, cheile sunt unice dar valorile se pot repeta
        students.put(1, "Victor");
        students.put(2, "Vasilica");
        students.put(3, "Victor");
        students.put(4, "Denis");

        System.out.println(students);
        System.out.println("Student 2: " + students.get(4));


        try {
            int x = 10/0;
        }
        catch (ArithmeticException e){
            System.out.println("Eroare: divizarea la 0!");
        }
        finally {
            System.out.println("Blocul finally se executa mereu");
        }

         */







    }
}

