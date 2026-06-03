public class mobile {
    public static void main(String[] args) {
        mymobile m = new mymobile();
        System.out.println("Brand: " + m.brand);
        System.out.println("Price: " + m.price);
        System.out.println("Color: " + m.color);
        System.out.println("Variant: " + m.variant);
        System.out.println("Features: " + m.features);
        m.use();
        m.on();
        m.off();
    }
}
class mymobile{
    String brand = "motorola";
    int price = 25000;
    String color ="green";
    String variant ="moto 70 fusion";
    String features = "fast charging,good camera,long battery life,more ai features,goog ui";
    void use(){
        System.out.println("use mobile for calling,watching videos,playing games and many more");
    }
    void on(){
        System.out.println("mobile on");

    }
    void off(){
        System.out.println("mobile off");
    }
}