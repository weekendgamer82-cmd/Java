public class Vegetable {
    String Colour;

    Vegetable(String Colour){
        this.Colour=Colour;
    }

    public String toString(){
        return "Vegetable "+"Colour "+Colour;
    }

    public static void main(String[] args) {
        Vegetable V1=new Vegetable("Orange");
        Vegetable V2=new Vegetable("Green");
        Vegetable V3=new Vegetable("Blue");

        System.out.println(V1);
        System.out.println(V2);
        System.out.println(V3);
    }
}
