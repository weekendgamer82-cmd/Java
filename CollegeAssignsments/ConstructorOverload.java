public class ConstructorOverload{
    double width, height;

    public ConstructorOverload() {
        width=1.0;
        height=1.0;
    }

    public ConstructorOverload(double width, double height){
        this.width=width;
        this.height=height;
    }

    double GetArea(){
        return width*height;
    }

    double GetPerimeter(){
        return 2*(width+height);
    }

    public static void main(String [] args){
        ConstructorOverload Default=new ConstructorOverload();
        System.out.println("Default area: "+Default.GetArea());
        System.out.println("Default perimeter: "+Default.GetPerimeter());

        ConstructorOverload Custom=new ConstructorOverload(4.0, 5.0);
        System.out.println("Custom area: "+Custom.GetArea());
        System.out.println("Custom perimeter: "+Custom.GetPerimeter());
    }

}