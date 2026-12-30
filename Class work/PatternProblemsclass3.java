public class PatternProblemsclass3 {
    public static void main(String[] args) {
        // 1. Half Pyramid.
        // halfPyramid(10);

        // 2. Inverted Half Pyramid.
        // invertedHalfPyramid(10);

        // 3. Full Pyramid.
        // fullPyramid(10);

        // 4. Love shape Pyramid.
        loveShapePyramid(10);
    }

    // static void halfPyramid(int n) {
    //     System.out.println("Half Pyramid");
    //     for (int i = 1; i <= n; i++) {
    //         for (int j = 1; j <= i; j++) {
    //             System.out.print("*");
    //         }
    //         System.out.println();
    //     }
    // }

    // static void invertedHalfPyramid(int n) {
    //     System.out.println("Inverted Half Pyramid");
    //     for (int i = n; i >= 1; i--) {
    //         for (int j = 1; j <= i; j++) {
    //             System.out.print("*");
    //         }
    //         System.out.println();
    //     }
    // }

    // static void fullPyramid(int n) {
    //     System.out.println("Full Pyramid");
    //     for (int i = 1; i <= n; i++) {
    //         for (int j = 1; j <= n - i; j++) {
    //             System.out.print(" ");
    //         }
    //         for (int j = 1; j <= 2 * i - 1; j++) {
    //             System.out.print("*");
    //         }
    //         System.out.println();
    //     }
    // }

    static void loveShapePyramid(int n) {
        System.out.println("Love Shape Pyramid");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                if (j == 1 || j == 2 * i - 1 || i == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}

