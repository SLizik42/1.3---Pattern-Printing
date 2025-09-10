import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String z = " x ";
        int startWidth = askWidth("Please input a positive integer for starting width. ");
        int midWidth = askWidth("Please input a positive integer for middle width. ");
        if (midWidth < startWidth) {
            System.out.println("Error: The middle width cannot be smaller than the starting width");
            System.exit(0);
        }
        int midHeight = askWidth("Please input a positive integer for middle height. ");
        int bottomWidth = askWidth("Please input a positive integer for bottom width. ");
        if (midWidth < bottomWidth) {
            System.out.println("Error: The middle width cannot be smaller than the bottom width");
            System.exit(0);
        }
        for (int x = startWidth; x <= midWidth; x++) {
            printline(x);
            System.out.println();
        }
        for (int x = 1; x <= midHeight - 1; x++) {
            printline(midWidth);
            System.out.println();
        }
        for (int x = midWidth - 1; x >= bottomWidth; x--) {
            printline(x);
            System.out.println();
        }
    }
        public static int askWidth(String prompt){
            System.out.print(prompt);
            Scanner scanner = new Scanner(System.in);
            int width = scanner.nextInt();
            if (width <= 0) {
                System.out.println("Error: Please input a positive integer for starting width. ");
                System.exit(0);
            }
            return width;
        }

        public static void printline ( int width){
            for (int i = 0; i < width; i++) {
                System.out.print(" x ");
            }
        }

}