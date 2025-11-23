class EmployeeDriver{
    public static void main(String[] args) {
        Employee e1=new Employee();
        Employee e2=new Employee();
        Employee e3=new Employee();

        e1.name="raghav";
        e1.salary=154651;
        e1.age=56;

        e2.name="kundan";
        e2.age=75;

        e3.name="ram";
        e3.age=85;


        System.out.println("====employeeinformation1=====");

       System.out.println("Object address of e1 is :"+e1);
       System.out.println("name of employee is:"+e1.name);
       System.out.println("age of employee is:"+e1.age);
       System.out.println("salary of the employee is:"+e1.salary);

       
        System.out.println("====employeeinformation2=====");

       System.out.println("Object address of e1 is :"+e2);
       System.out.println("name of employee is:"+e2.name);
       System.out.println("age of employee is:"+e2.age);
       System.out.println("salary of the employee is:"+e2.salary);

       
        System.out.println("====employeeinformation3=====");

       System.out.println("Object address of e3 is :"+e3);
       System.out.println("name of employee is:"+e3.name);
       System.out.println("age of employee is:"+e3.age);
       System.out.println("salary of the employee is:"+e1.salary);




    }
}