class ComprehensiveIntermediate01_05 {
    public static void main(String[] args) {

        System.out.println("かけ算 九九表");

        // 上の数字
        System.out.print("   ");
        for (int j = 1; j <= 9; j++) {
            System.out.printf("%3d", j);
        }
        System.out.println();

        // 本体
        for (int i = 1; i <= 9; i++) {

            // 左の数字
            System.out.printf("%3d", i);

            for (int j = 1; j <= 9; j++) {
                System.out.printf("%3d", i * j);
            }

            System.out.println();
        }
    }
}
