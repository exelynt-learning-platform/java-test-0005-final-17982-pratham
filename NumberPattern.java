public class NumberPattern {
    public static void main(String[] args) {

        int num = 1;

        for(int i = 1; i <= 3; i++) {        // rows
            for(int j = 1; j <= 5; j++) {    // columns
                System.out.print(num + " ");
                num++;
            }
            System.out.println();            // move to next line
        }
    }
}