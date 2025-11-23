class LaptopDriver{
	public static void main(String[] args){
		Laptop l1=new Laptop();
		Laptop l2=new Laptop();
		Laptop l3=new Laptop();
		Laptop l4=new Laptop();

                l1.setDetails("HP",10,500,"Silver");
	        l2.setDetails("Dell",16,1024,"Black");
		l3.setDetails("Asus",8,512,"White");
		l4.setDetails("Mac",8,256,"Silver");
		
		l1.printDetails();
		l2.printDetails();
		l3.printDetails();
		l4.printDetails();
	}
}
	
		