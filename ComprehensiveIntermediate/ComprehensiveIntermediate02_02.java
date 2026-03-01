import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ComprehensiveIntermediate02_02 {

    public static void main(String[] args) {

        // MenuManager を作成
        MenuManager manager = new MenuManager();

        // サンドイッチメニューの表示
        manager.showMenu("sandwitch");

        // サンドイッチメニューにビッグバーガーを追加
        manager.setMenu("sandwitch", "ビッグバーガー");

        // サンドイッチメニューの表示
        manager.showMenu("sandwitch");

        // 「ホットミルク」を検索
        manager.searchMenu("ホットミルク");

        // 「オレンジジュース」を検索
        manager.searchMenu("オレンジジュース");
    }
}

// メニューを管理するクラス
class MenuManager {

    // カテゴリ→メニュー一覧のMap
    Map<String, ArrayList<String>> map = new HashMap<>();

    MenuManager() {

        // サンドイッチ
        ArrayList<String> list = new ArrayList<>();
        list.add("ハンバーガー");
        list.add("チーズバーガー");
        list.add("ダブルチーズバーガー");
        map.put("sandwitch", list);

        // ドリンク
        list = new ArrayList<>();
        list.add("コーラ");
        list.add("オレンジジュース");
        list.add("コーヒー");
        map.put("drink", list);

        // サイドメニュー
        list = new ArrayList<>();
        list.add("フライドポテト");
        list.add("チキンナゲット");
        list.add("アップルパイ");
        map.put("sidemenu", list);
    }

    // メニュー検索
    void searchMenu(String menu) {

        // 全カテゴリを調べる
        for (String category : map.keySet()) {

            ArrayList<String> list = map.get(category);

            // メニューが含まれているか確認
            if (list.contains(menu)) {

                System.out.println(
                        menu + "は" + category + "に含まれています。");
                return;
            }
        }

        System.out.println("該当するメニューはありません。");
    }

    // メニュー追加
    void setMenu(String category, String menu) {

        ArrayList<String> list = map.get(category);

        // リストに追加
        list.add(menu);
    }

    // メニュー表示
    void showMenu(String category) {

        ArrayList<String> list = map.get(category);

        // 一覧表示
        System.out.println(list);
    }
}
