import java.util.Random;
import java.util.Scanner;

class ComprehensiveIntermediate02_04 {
    public static void main(String[] args) {
        System.out.println("ジャンケン");

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        while (true) {
            System.out.print("0:グー 1:チョキ 2:パー ＞数字を入力してください：");

            int i;

            try {
                i = sc.nextInt();
            } catch (Exception e) { // 数字以外が入力された時の処理
                System.out.println("数字を入力してください。");
                sc.next();
                continue;
            }

            if (i != 0 && i != 1 && i != 2) { // 0,1,2以外の数字が入力された時の処理
                System.out.println("0,1,2のいずれかを入力してください。");
                continue;
            }

            // 相手の手を決める
            int j = rand.nextInt(3);

            // 数字をじゃんけんの手(文字列)に変換
            String[] hands = { "グー", "チョキ", "パー" };

            // お互いのじゃんけんの手を出力
            System.out.println("あなた：" + hands[i]);
            System.out.println("相手：" + hands[j]);

            // じゃんけん結果を出力
            if (i == j) {
                System.out.println("あいこです。");
            } else if ((i == 0 && j == 1) ||
                       (i == 1 && j == 2) ||
                       (i == 2 && j == 0)) {
                System.out.println("あなたの勝ちです。");
            } else {
                System.out.println("あなたの負けです。");
            }

            break; // 1回勝負したら終わり
        }

        sc.close();
    }
}
