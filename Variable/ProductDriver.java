class ProductDriver{
    public static void main(String[] args){
        Product p1=new Product();
        Product p2=new Product();
        Product p3=new Product();

        p1.model=2019;
        p2.color="Red";
        p3.price=548421;

        System.out.println("====Product1Details====");
        System.out.println("Object address of P1 is:"+p1);
        System.out.println("model of p1 is:"+p1.model);
        System.out.println("color of p1 is:"+p1.color);

        System.out.println("====Product2Details====");
        System.out.println("Object address of P2 is:"+p2);
        System.out.println("model of p2 is:"+p2.model);
        System.out.println("color of p2 is:"+p2.color);

        System.out.println("====Product3Details====");
        System.out.println("Object address of P3 is:"+p3);
        System.out.println("model of p3 is:"+p3.model);
        System.out.println("color of p3 is:"+p3.color);
    }
}