package Abstraction;

abstract class Car {

    boolean isSedan;
    int seats;

   
    Car(boolean isSedan, int seats) {
        this.isSedan = isSedan;
        this.seats = seats;
    }

    
    boolean getIsSedan() {
        return isSedan;
    }

    int getSeats() {
        return seats;
    }

    
    abstract int getMileage();
}

