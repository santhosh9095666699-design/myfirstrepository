public class personalinformation {
    public static void main(String[] args) {
        personal p = new personal();
        System.out.println("Name: " + p.name);
        System.out.println("Age: " + p.age);
        System.out.println("Gender: " + p.gender);
        System.out.println("Currently: " + p.currrently);
        System.out.println("Hobbies: " + p.hobbies);
        p.eat();
    }
}
class personal{
    String name ="R.santhosh";
    int age = 17;
    String gender = "male";
    String currrently = "college student";
    String hobbies = "playing chess,coding";
    
    void eat(){
        System.out.println("if hungre eat food and drink water to survive");
    }}
