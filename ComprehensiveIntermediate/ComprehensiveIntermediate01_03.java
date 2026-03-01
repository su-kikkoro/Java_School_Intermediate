import java.util.Scanner;

class ComprehensiveIntermediate01_03 {
    public static void main(String[] args) {

        System.out.println("二次方程式 ax^2 + bx + c = 0 の係数を入力してください");

        Scanner sc = new Scanner(System.in);

        System.out.print("a を入力してください＞ ");
        double a = sc.nextDouble();

        System.out.print("b を入力してください＞ ");
        double b = sc.nextDouble();

        System.out.print("c を入力してください＞ ");
        double c = sc.nextDouble();

        System.out.println("二次方程式" + a + "x^2 + " + b + "x + " + c + "の解を判定します");

        double D = b * b - 4 * a * c;

        if (D > 0) {
            System.out.println("2つの実数解があります");
        } else if (D == 0) {
            System.out.println("重解があります");
        } else {
            System.out.println("2つの虚数解があります");
        }

        sc.close();

    }
}
