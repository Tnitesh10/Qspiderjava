class Laptop{
	String name;
	int ram;
	int hd;
	String color;

	public void setDetails(String n,int r,int h,String c){
		 name=n;
		 ram=r;
		 hd=h;
		 color=c;
	}
	
	public void printDetails(){
		System.out.println("Name is:"+name);
		System.out.println("Ram is:"+ram+"GB");
		System.out.println("HD Size is:"+hd+"GB");
		System.out.println("color is:"+color);
	}
}