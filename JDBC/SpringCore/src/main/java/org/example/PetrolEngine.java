package org.example;

public class PetrolEngine implements IEngine {
    public PetrolEngine(){
        System.out.println("Petrol Engine Call");
    }
    @Override
    public int start() {
        System.out.println("Petrol Engine used");
        return 1;
    }
}
