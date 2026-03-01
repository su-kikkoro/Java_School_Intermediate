import java.util.Random;
import java.util.Scanner;

class ComprehensiveIntermediate02_03 {
    public static void main(String[] args) {
        System.out.println("ゾロ目で大当たり！");
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.print("begin と入力してください＞");
        String input = sc.nextLine(); // 文字列を認識する
        if (!input.equals("begin")) { // 正しくない入力を処理する
            System.out.println("違う文字が入力されたので処理を終了します。");
            sc.close();
            return; // プログラム終了
        }

        boolean isWin = false;

        for (int i = 1; i <= 30; i++) {
            int value1 = random.nextInt(10);
            int value2 = random.nextInt(10);
            int value3 = random.nextInt(10);

            System.out.println(i + "回目：" + value1 + value2 + value3);

            if (value1 == value2 && value2 == value3) {
                System.out.println(i + "回目で大当たりです。おめでとうございます。");
                isWin = true; // 当たった状態に書き換え
                break;
            }
        }

        if (isWin == false) {
            System.out.println("残念でした。終わります。");
        }
    }
}
