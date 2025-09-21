class base{
    base(){
        System.out.println("I am a base class constructor");
    }
    base(int a){
        System.out.println("I am a base class overloaded constructor with value a = " +a);
    }
}
class derived extends base{
    derived(){
        super(0);
        System.out.println("I am a derived class constructor");
    }
}
class cons_prac {
    public static void main(String args[]) {
        base b = new base();
        derived d = new derived();
    }
}