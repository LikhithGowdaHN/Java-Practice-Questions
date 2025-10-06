class animal {
    public void sound(){
        System.out.println("aniaml makes a sound");
    }  
}

class dog extends animal{
    @Override
    public void sound(){
        System.out.println("dog barks");
    }
    public void parentSound(){
        super.sound();
    }
}
public class sup{
    public static void main(String[] args) {
        dog Dog = new dog();
        Dog.sound();
        Dog.parentSound();
    }
}