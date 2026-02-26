
interface Vehicles {

    void moveforward();

    void movereverse();
}

class Toyota implements Vehicles {

    public void moveforward() {
        System.out.println("Moving forward");
    }

    public void movereverse() {
        System.out.println("Moving reverse");
    }
}

class Vehicle {

    public static void main(String[] args) {
        Toyota v1 = new Toyota();
        v1.moveforward();
        v1.movereverse();
    }
}
