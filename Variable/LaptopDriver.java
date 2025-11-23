class LaptopDriver{
    public static void main(String[] args) {
        Laptop l1=new Laptop();
        Laptop l2=new Laptop();
        Laptop l3=new Laptop();

        l1.model="vectus";
        l2.model="pavilion";
        l2.color="silver";
        l3.color="black";
        l3.brand="dell";

        System.out.println("====laptop1 details====");
        System.out.println("Object address is:"+l1);
        System.out.println("Brand is :"+l1.brand);
        System.out.println("Laptop color is:"+l1.color);
        System.out.println("====laptop2 details====");
        System.out.println("Object address is:"+l2);
        System.out.println("Brand is :"+l2.brand);
        System.out.println("Laptop color is:"+l2.color);
        System.out.println("====laptop3 details====");
        System.out.println("Object address is:"+l3);
        System.out.println("Brand is :"+l3.brand);
        System.out.println("Laptop color is:"+l3.color);

    }
}