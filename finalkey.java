class parent{
    public final void someMethod(){
        System.out.println("this is final in parent");
    }
}

class Child extends parent{
   // public void someMethod(){
       // System.out.println("this is method in child");

   // }
}



public class finalkey {
    public static void main(String[] args) {
        parent p=new parent();
        Child c=new Child();
        p.someMethod();
        c.someMethod();

        animal obj = new animal();
        obj.sound();
        }
    }
