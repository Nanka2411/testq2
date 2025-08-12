import java.util.Scanner;
public class SpeedFineApplication {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        String citizenName;
        int speed;


        System.out.println(" Enter the person name :");
        citizenName= scanner.next();

        System.out.println("Enter the speed :");
        speed= scanner.nextInt();


        SpeedingFines sf = new SpeedingFines(citizenName,speed);
        sf.PrintFine();



    }
}