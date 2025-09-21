public class vEhicle_inheritence {
    public static void main(String args[]) {
        car Car = new car();
        Car.drive();
    }
}

class vehicle{
    void drive() {
        System.out.println("Repairing a car");
    }
}

class car extends vehicle {
     void drive(){
        System.out.println("Repairing a car");
    }
}