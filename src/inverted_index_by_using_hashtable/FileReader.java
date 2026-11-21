package inverted_index_by_using_hashtable;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileReader {

    // Kendi yazdığımız Trim metodu (Baş ve sondaki boşlukları temizler)
    public static String myTrim(String s) {
        if (s == null) return "";
        int start = 0;
        int end = s.length() - 1;

        while (start <= end && s.charAt(start) <= ' ') {
            start++;
        }
        while (end >= start && s.charAt(end) <= ' ') {
            end--;
        }

        if (start > end) {
            return "";
        }
        return s.substring(start, end + 1);
    }

    // BİREBİR HOCANIN VERDİĞİ DELIMITERS TANIMI:
    private static final String DELIMITERS = "[-+=" +
            " " +        //space
            "\r\n " +    //carriage return line fit
            "1234567890" + //numbers
            "’'\"" +       // apostrophe
            "(){}<>\\[\\]" + // brackets
            ":" +        // colon
            "," +        // comma
            "‒–—―" +     // dashes
            "…" +        // ellipsis
            "!" +        // exclamation mark
            "." +        // full stop/period
            "«»" +       // guillemets
            "-‐" +       // hyphen
            "?" +        // question mark
            "‘’“”" +     // quotation marks
            ";" +        // semicolon
            "/" +        // slash/stroke
            "⁄" +        // solidus
            "␠" +        // space?   
            "·" +        // interpunct
            "&" +        // ampersand
            "@" +        // at sign
            "*" +        // asterisk
            "\\" +       // backslash
            "•" +        // bullet
            "^" +        // caret
            "¤¢$€£¥₩₪" + // currency
            "†‡" +       // dagger
            "°" +        // degree
            "¡" +        // inverted exclamation point
            "¿" +        // inverted question mark
            "¬" +        // negation
            "#" +        // number sign (hashtag)
            "№" +        // numero sign ()
            "%‰‱" +      // percent and related signs
            "¶" +        // pilcrow
            "′" +        // prime
            "§" +        // section sign
            "~" +        // tilde/swung dash
            "¨" +        // umlaut/diaeresis
            "_" +        // underscore/understrike
            "|¦" +       // vertical/pipe/broken bar
            "⁂" +        // asterism
            "☞" +        // index/fist
            "∴" +        // therefore sign
            "‽" +        // interrobang
            "※" +          // reference mark
            "]";

    public static String loadDelimiters(String filePath) {
        return DELIMITERS;
    }

    // 2. STOP-WORDS Okuma (Kendi LinearProbing tablomuzu kullanıyoruz)
    public static LinearProbingHash<String, Boolean> loadStopWords(String filePath) {
        LinearProbingHash<String, Boolean> stopWords = new LinearProbingHash<>(1103, 0.5, false);
        File file = new File(filePath);

        try {
            Scanner scan = new Scanner(file, "UTF-8");
            while (scan.hasNextLine()) {
                String word = myTrim(scan.nextLine()).toLowerCase();
                if (!word.isEmpty()) {
                    stopWords.put(word, true);
                }
            }
            scan.close();
            System.out.println("Stop-words yüklendi (" + filePath + ").");
        } catch (FileNotFoundException e) {
            System.out.println("HATA: stop_words_en.txt bulunamadı!");
        }
        return stopWords;
    }

    // 3. BBC Klasörünü Gezme ve İndeksleme (Süreyi ölçüp döner)
    public static long indexBBCDataset(String bbcPath, InvertedIndex index, LinearProbingHash<String, Boolean> stopWords, String delimiters) {
        File bbcFolder = new File(bbcPath);
        if (!bbcFolder.exists()) {
            System.out.println("HATA: bbc klasörü bulunamadı!");
            return 0;
        }

        System.out.println("BBC dosyaları taranıyor, lütfen bekleyin...");
        long start = System.currentTimeMillis();

        int[] fileCount = new int[1];
        traverseAndIndex(bbcFolder, index, stopWords, delimiters, fileCount);

        long end = System.currentTimeMillis();
        long indexingTime = end - start;
        System.out.println("İndeksleme bitti! Toplam okunan dosya: " + fileCount[0] + " adet. Süre: " + indexingTime + " ms.");
        return indexingTime;
    }

    // Tüm alt klasörleri derinlemesine gezen yardımcı metot
    private static void traverseAndIndex(File dir, InvertedIndex index, LinearProbingHash<String, Boolean> stopWords, String delimiters, int[] fileCount) {
        File[] files = dir.listFiles();
        if (files == null) return;

        for (File f : files) {
            if (f.isDirectory()) {
                traverseAndIndex(f, index, stopWords, delimiters, fileCount);
            } else if (f.isFile() && f.getName().endsWith(".txt")) {
                String docName = f.getParentFile().getName() + "_" + f.getName();
                readAndIndexFile(f, docName, index, stopWords, delimiters);
                fileCount[0]++;
            }
        }
    }

    // Tek bir dosyayı okuyan yardımcı metot (Birebir hocanın istediği split(DELIMITERS))
    private static void readAndIndexFile(File file, String docName, InvertedIndex index, LinearProbingHash<String, Boolean> stopWords, String delimiters) {
        try {
            Scanner scan = new Scanner(file, "UTF-8");
            while (scan.hasNextLine()) {
                String line = scan.nextLine();
                
                // HOCANIN VERDİĞİ PARÇALAMA SATIRI:
                String[] words = line.split(DELIMITERS);

                for (String w : words) {
                    w = myTrim(w).toLowerCase();
                    if (!w.isEmpty() && stopWords.get(w) == null) {
                        index.add(w, docName);
                    }
                }
            }
            scan.close();
        } catch (FileNotFoundException e) {
            System.out.println("Dosya açılamadı: " + file.getName());
        }
    }

    // 4. ARAMA İÇİN 1000 KELİMEYİ OKUMA
    public static String[] loadSearchWords(String filePath) {
        String[] searchWords = new String[1000];
        File file = new File(filePath);

        try {
            Scanner scan = new Scanner(file, "UTF-8");
            int index = 0;
            while (scan.hasNextLine() && index < 1000) {
                String word = myTrim(scan.nextLine()).toLowerCase();
                if (!word.isEmpty()) {
                    searchWords[index++] = word;
                }
            }
            scan.close();
            System.out.println("1000 kelimelik arama listesi yüklendi (" + index + " kelime).");
        } catch (FileNotFoundException e) {
            System.out.println("HATA: 1000.txt bulunamadı!");
        }
        return searchWords;
    }
}