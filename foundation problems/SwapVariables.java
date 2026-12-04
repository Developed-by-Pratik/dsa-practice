public class SwapVariables {

    public static void main(String[] args) {

        int a = 10;
        int b = 20;
        System.out.println("A : " + a + " B : " + b);

        // using third variable 
//        int c = a;
//        a = b;
//        b = c;
//        System.out.println("A : " + a + " B : " + b);


        // without using third variable
        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("A : " + a + " B : " + b);

    }

}
