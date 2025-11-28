package org.example;

public class Car {
    IEngine engine;

    public void setEngine(IEngine engine) {
        this.engine = engine;
    }
    public void drive(){
        if(engine.start()>0){
            System.out.println("Car started");
        }else {
            System.out.println("Car not start yet....");
        }
    }
}
