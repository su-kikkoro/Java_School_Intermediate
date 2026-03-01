import java.util.Scanner;

class ComprehensiveIntermediate01_02 {
    public static void main(String[] args) {

        System.out.println("3つの整数が小さい順（等しくてもよい）に並んでいるか判定します");

        Scanner sc = new Scanner(System.in);

        System.out.println("整数を3つ入力してください");

        System.out.print("1つ目の整数＞ ");
        int a = sc.nextInt();

        System.out.print("2つ目の整数＞ ");
        int b = sc.nextInt();

        System.out.print("3つ目の整数＞ ");
        int c = sc.nextInt();

        if (a <= b && b <= c) {
            System.out.println("OK");
        } else {
            System.out.println("NG");
        }

        sc.close();

    }
}
