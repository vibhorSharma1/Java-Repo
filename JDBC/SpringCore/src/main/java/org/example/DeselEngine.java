package org.example;

public class DeselEngine implements IEngine {
    public DeselEngine(){
        System.out.println("Desel Engine Call");
    }
    @Override
    public int start() {
        return 1;
    }
}
