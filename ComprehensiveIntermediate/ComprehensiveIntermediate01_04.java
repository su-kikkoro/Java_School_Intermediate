import java.util.Scanner;

class ComprehensiveIntermediate01_04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("美術館の入場人数を入力してください＞ ");

        int i = sc.nextInt();

        if (i <= 0) {
            System.out.println("人数を正しく入力してください（1人以上）。");
            sc.close();
            return;
        }

        int j;

        if (i <= 4) {
            j = 600 * i;
        } else if (i <= 19) {
            j = 550 * i;
        } else {
            j = 500 * i;
        }

        System.out.println("入場料金の合計は" + j + " 円です");

        sc.close();

    }
}
