class pattern3{
    public static void triangle(int i ){
        if(i<=0){
            return;
        }
        star(i);
        System.out.println();
        triangle(--i);
    }   
    public static void star(int i ){  //recursive function to print the pattern of stars in a triangle shape
        if(i<=0){
            return;
        }
        System.out.print("*");  //prints star on the console window
        star(i-1);
    }    
         
    public static void main(String[] args) {
        triangle(5);
    }
}