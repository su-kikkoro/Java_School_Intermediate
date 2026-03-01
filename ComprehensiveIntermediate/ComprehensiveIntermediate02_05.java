class ComprehensiveIntermediate02_05 {

    // ジュース用クラス
    static class Juice {

        // 商品情報
        private String name;
        private String flavor;
        private int price;

        // ジュース作成時の初期設定
        Juice(String name, String flavor, int price) {
            this.name = name;
            this.flavor = flavor;
            this.price = price;
        }

        // 購入時の表示
        void buyDrink() {
            System.out.println(
                    name + " の " + flavor
                            + " 味です。" + price
                            + " 円になります。");
        }
    }

    // コーヒー用クラス
    static class Coffee {

        // 商品情報
        private String name;
        private String sweet;
        private String milk;
        private int price;

        // コーヒー作成時の初期設定
        Coffee(String name, String sweet, String milk, int price) {
            this.name = name;
            this.sweet = sweet;
            this.milk = milk;
            this.price = price;
        }

        // 購入時の表示
        void buyDrink() {
            System.out.println(
                    name + " の甘さは " + sweet
                            + "、 ミルク " + milk
                            + "です。 " + price + " 円になります。");
        }
    }

    // メイン
    public static void main(String[] args) {

        // 中身を作る
        Juice j1 = new Juice("バヤリース", "オレンジ", 130);
        Juice j2 = new Juice("午後の紅茶", "レモンティー", 150);

        Coffee c1 = new Coffee("ボス", "控え目", "無し", 110);
        Coffee c2 = new Coffee("ジョージア", "甘め", "入り", 120);

        // 結果を表示する
        j1.buyDrink();
        j2.buyDrink();
        c1.buyDrink();
        c2.buyDrink();
    }
}
