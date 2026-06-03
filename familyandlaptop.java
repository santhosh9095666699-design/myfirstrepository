public class familyandlaptop {
    public static void main(String[] args) {
      task t1 = new task();
      System.out.println("family tree size: " + task.familytreesize);  
    }
}
class task{
    static int familytreesize = 5;
    static String laptopname = "hp";
    task(){
        System.out.println("family tree size: " + familytreesize);
        System.out.println("laptop name: " + laptopname);
    }
}
