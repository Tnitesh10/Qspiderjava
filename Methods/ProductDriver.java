class ProductDriver{
	public static void main(String[]args){
	Product p1=new Product();
	Product p2=new Product();
	Product p3=new Product();

	p1.setDetails("ponds",35647,102,"facewash");
	p2.setDetails("biscuit",5,45485,"Parle");
	p3.setDetails("kurkure",4564,5,"parle");

	p1.printDetails();
	p2.printDetails();
	p3.printDetails();

      }
}