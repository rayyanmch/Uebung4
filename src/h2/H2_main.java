package h2;

public class H2_main {
    public static void main(String[] args) {
        boolean x = false;
        boolean y = false;
        boolean a = true;
        boolean b = false;
        boolean c = false;
        int input = 10;

        if(input == 10 || input == 11){
            x = true;
        } else {
            x = false;
        }
        if(input == 1 || input == 11){
            y = true;
        } else {
            y = false;
        }

        boolean e1 = x;

        
        boolean e2 = y;
        boolean e3 = !(x == y);

        if(e1 && e2){
            a = true;
        } else {
            a = false;
        }

        if(e3 || e1){
            b = true;
        } else {
            b = false;
        }

        if(!y){
            c = true;
        } else {
            c = false;
        }

        System.out.println("x: " + x);
        System.out.println("y: " + y);
        System.out.println("a: " + a);
        System.out.println("b: " + b);
        System.out.println("c: " + c);
    }
}
