class Product{
	String name;
        int model;
	double price;
	String brand;
	
	public void setDetails(String n,int m, double p,String b){
			name=n;
			model=m;
			price=p;
			brand=b;
	}
	public void printDetails(){
		System.out.println("Name is:"+name);
		System.out.println("Brand is:"+brand);
		System.out.println("Model is:"+model);
		System.out.println("Price is:"+price);
		
	
	}
}