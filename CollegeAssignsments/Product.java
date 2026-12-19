public class Product {
    String ProductID;
    String ProductName;
    float Price;

    Product(){
        ProductID="";
        ProductName="";
        Price=0;
    }

    Product(String ProductID, String ProductName, float Price){
        this.ProductID=ProductID;
        this.ProductName=ProductName;
        this.Price=Price;
    }

    public String toString(){
        return "Product ID: " +ProductID+ 
        "\nProduct Name: " +ProductName+ 
        "\nPrice: "+Price+
        "\n";

    }

    public static void main(String[] args) {
        Product obj1=new Product();
        Product obj2=new Product("22AB13", "Soap", 100);
        System.out.println(obj1);
        System.out.println(obj2);
    }
}