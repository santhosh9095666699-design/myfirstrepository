interface sports{
    void play();}
interface culturals{
    void dance();

} 
interface decipline{
    void followrules();

}      
interface study{
    void readbooks();
}  
class me implements sports,culturals,decipline,study{
    public void play(){
        System.out.println("i play cricket");
    }
    public void dance(){
        System.out.println("i dance bharatanatyam");
    }
    public void followrules(){
        System.out.println("i follow rules");
    }
    public void readbooks(){
        System.out.println("i read books");
    }
}  

class multiple {
    public static void main(String[] args) {
    me man =new me();
    man.play();
    man.dance();
    man.followrules();
    man.readbooks();

     

        
    }
    
}
