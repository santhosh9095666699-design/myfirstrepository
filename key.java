class myfriendchess{
    String coachname ="ram";
}
class mychess extends myfriendchess{
    String coachname = "srinivasan";

    void display(){
        System.out.println(super.coachname);
        System.out.println(this.coachname);

    }
}
class key {
    public static void main(String[] args) {
      mychess c = new mychess();
      c.display();  
    }
    
}
