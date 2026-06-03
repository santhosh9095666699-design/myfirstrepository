import java.util.Scanner;
public class pin {
    public static void main(String[] args) {
        int ChangedPin;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your new pin");
            ChangedPin = sc.nextInt();
            pin1 p = new pin1();
            
            p.changePin(ChangedPin);
            sc.close();



         
       
        
    }
}
class pin1{
    private int pin = 1234;
    void changePin(int pin){
        int yourpin;
        Scanner sc = new Scanner(System.in);
       
        System.out.println("enter your old  pin");
        yourpin = sc.nextInt();
        sc.close();
        
        if ( this.pin == yourpin ){
        this.pin = pin;
        System.out.println("pin changed successfully");
        }
            
        else{
            System.out.println("invalid pin");
            }

            
    }
}