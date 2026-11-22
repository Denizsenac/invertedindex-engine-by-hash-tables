package inverted_index_by_using_hashtable;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileReader {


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

    public static LinearProbingHash<String, Boolean> loadStopWords(String Path) {
        LinearProbingHash<String, Boolean> stopWordsList = new LinearProbingHash<>(1103, 0.5, false);
        File file = new File(Path);

        try 
        {
        	
            Scanner scan = new Scanner(file, "UTF-8");
            while (scan.hasNextLine()) {
                String word = myTrim(scan.nextLine()).toLowerCase();
                
                if (!word.isEmpty()) 
                {
                	stopWordsList.put(word, true);
                }
            }
            scan.close();
            System.out.println("Stop-words loaded. (" + Path + ").");
        } 
        catch (FileNotFoundException e) 
        {
        	
            System.out.println("ERROR: stop_words_en.txt not found!");
        }
        return stopWordsList;
    }

    public static long indexBBCData(String bbcPath, InvertedIndex index, LinearProbingHash<String, Boolean> stopWords, String delimiters) {
        File bbcFolder = new File(bbcPath);
        if (!bbcFolder.exists()) {
            System.out.println("ERROR: bbc folder did not found!");
            return 0;
        }

        System.out.println("BBC files are analyzing");
        long startTime = System.currentTimeMillis();

        int[] fileCount = new int[1];
        
        traversingIndexing(bbcFolder, index, stopWords, delimiters, fileCount);

        long endTime = System.currentTimeMillis();
        long indexingTime = endTime- startTime;
        
        System.out.println("Total analyzed files: " + fileCount[0] + " Indexing time: " + indexingTime + " ms.");
        return indexingTime;
    }

    private static void traversingIndexing(File directory, InvertedIndex index, LinearProbingHash<String, Boolean> stopWords, String delimiters, int[] fileCounter) {
        File[] files = directory.listFiles();
        if (files == null) return;

        for (int i = 0; i < files.length; i++) {
            File file = files[i];
            
            if (file.isDirectory()) 
            {
            	traversingIndexing(file, index, stopWords, delimiters, fileCounter);
            } 
            else if (file.isFile() && file.getName().endsWith(".txt")) 
            	
            {
                String documentName = file.getParentFile().getName() + "_" + file.getName();
                readingIndexingFile(file, documentName, index, stopWords, delimiters);
                fileCounter[0]++;
            }
        }
    }

    private static void readingIndexingFile(File file, String docName, InvertedIndex index, LinearProbingHash<String, Boolean> stopWords, String delimiters) {
        try {
            Scanner scan = new Scanner(file, "UTF-8");
            
            while (scan.hasNextLine()) {
                String line = scan.nextLine();
                
                //given code in delimeters 
                String[] words = line.split(DELIMITERS);

                for (int i = 0; i < words.length; i++) {
                    String w = myTrim(words[i]).toLowerCase();
                    if (!w.isEmpty() && stopWords.get(w) == null) {
                        index.add(w, docName);
                    }
                }
            }
            scan.close();
        } catch (FileNotFoundException e) 
        {
            System.out.println("File Not Found: " + file.getName());
        }
    }

    public static String[] loadSearchWords(String filePath) {
        String[] searchWords = new String[1000];
        File file = new File(filePath);

        try 
        {
            Scanner scan = new Scanner(file, "UTF-8");
            int index = 0;
            while (scan.hasNextLine() && index < 1000) {
                String word = myTrim(scan.nextLine()).toLowerCase();
                if (!word.isEmpty()) {
                    searchWords[index++] = word;
                }
            }
            scan.close();
            System.out.println("'1000' file is loaded (" + index + " words).");
        } 
        catch (FileNotFoundException e) {
            System.out.println("ERROR: 1000.txt not found!");
        }
        return searchWords;
    }
    
    public static String myTrim(String string) 
    {
        if (string == null) return "";
        int startPoint = 0;
        int endPoint = string.length() - 1;

        while (startPoint <= endPoint&& string.charAt(startPoint) <= ' ') {
        	startPoint++;
        }
        while (endPoint>= startPoint&& string.charAt(endPoint) <= ' ') 
        {
        	endPoint--;
        }

        if (startPoint> endPoint) 
        {
            return "";
        }
        return string.substring(startPoint,endPoint+ 1);
    }
}