import java.util.Scanner;

class ComprehensiveIntermediate01_01 {
    public static void main(String[] args) {

        System.out.println("入力した整数を、偶数ならばeven、奇数ならばoddと表示します");

        Scanner sc = new Scanner(System.in);

        System.out.println("整数を入力してください＞ ");
        int number = sc.nextInt();

        if (number % 2 == 0) {
            System.out.println("even");
        } else {
            System.out.println("odd");
        }

        sc.close();

    }
}
