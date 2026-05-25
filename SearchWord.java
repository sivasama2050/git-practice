// mainメソッドを含むSearchWordクラスを書く
import java.io.*;

public class SearchWord {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("使用方法: java SearchWord テキストファイル名 キーワード");
            System.out.println("例: java SearchWord java.txt java");
            System.exit(0);
        }
        //branch

        String textname = args[0];
        String keyword = args[1];
        int keywordLength = keyword.length();

        try {
            String line;
            int linenum = 1;
            FileInputStream is = new FileInputStream(textname);
            BufferedReader reader = new BufferedReader(new InputStreamReader(is));

            while ((line = reader.readLine()) != null) {
                int index = line.indexOf(keyword);

                if (index >= 0) {
                    int start = Math.max(0, index - 5);
                    int end = Math.min(line.length(), index + keywordLength + 5);
                    System.out.println("【" + linenum + "行目】 " + keyword + " は " + (index + 1) + " 文字目から " + (index + keywordLength) + " 文字目に含まれます");
                    System.out.println("前後の文脈: " + line.substring(start, end));
                }
                linenum++;
            }
            reader.close();

        } catch (FileNotFoundException e) {
            System.out.println(textname + " が見つかりません");
        } catch (IOException e) {
            System.out.println("エラー: " + e);
        }
    }
}

