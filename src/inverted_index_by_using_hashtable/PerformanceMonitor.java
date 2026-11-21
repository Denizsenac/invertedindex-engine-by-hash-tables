package inverted_index_by_using_hashtable;


import java.util.Scanner;

public class PerformanceMonitor {
	
	
	
	 private String delimiters;
	    private LinearProbingHash<String, Boolean> stopWords;
	    private String[] searchWords;
	    private InvertedIndex lastIndex;
	    public PerformanceMonitor() {
	        // Ortak kaynakları bir kere yüklüyoruz
	        this.delimiters = FileReader.loadDelimiters("delimiters.txt");
	        this.stopWords = FileReader.loadStopWords("stop_words_en.txt");
	        this.searchWords = FileReader.loadSearchWords("1000.txt");
	    }
	    // PDF Sayfa 4'teki 8 senaryoyu koşturan ve Table 1'i basan metot
	    public void runPerformanceMatrix() {
	        System.out.println("\n--------------------------------------------------");
	        System.out.println("Table 1: 8 Farklı Senaryonun Testi Başlatılıyor...");
	        System.out.println("--------------------------------------------------\n");
	        double[] loadFactors = {0.5, 0.8};
	        String[] hashFunctions = {"SSF", "PAF"};
	        String[] collisionTypes = {"LP", "DH"};
	        String[] resultsTable = new String[8];
	        int tableRowIndex = 0;
	        for (double lf : loadFactors) {
	            for (String hf : hashFunctions) {
	                for (String ct : collisionTypes) {
	                    
	                    System.out.println("\n>>> TEST KOŞULUYOR: [LoadFactor=" + (int)(lf * 100) + "%, Hash=" + hf + ", Collision=" + ct + "] <<<");
	                    InvertedIndex index = new InvertedIndex(hf, ct, 1000, lf);
	                    this.lastIndex = index;
	                    // 1. İndeksleme süresi
	                    long indexingTime = FileReader.indexBBCDataset("bbc", index, stopWords, delimiters);
	                    System.out.println("DIŞ TABLODAKİ TOPLAM KELİME SAYISI: " + index.outerTable.size());
	                    // 2. Çakışma sayısı
	                    int collisionCount = index.getCollisionCount();
	                    // 3. 1000 kelimelik arama süreleri
	                    long totalSearchTime = 0;
	                    long minSearchTime = Long.MAX_VALUE;
	                    long maxSearchTime = Long.MIN_VALUE;
	                    for (String word : searchWords) {
	                        if (word == null) continue;
	                        long tStart = System.nanoTime();
	                        index.search(word);
	                        long duration = System.nanoTime() - tStart;
	                        totalSearchTime += duration;
	                        if (duration < minSearchTime) minSearchTime = duration;
	                        if (duration > maxSearchTime) maxSearchTime = duration;
	                    }
	                    double avgSearchTime = (double) totalSearchTime / searchWords.length;
	                    String row = String.format("| a=%-3d%% | %-4s | %-2s | %-15d | %-14d ms | %-12.2f ns | %-12d ns | %-12d ns |",
	                            (int)(lf * 100), hf, ct, collisionCount, indexingTime, avgSearchTime, minSearchTime, maxSearchTime);
	                    
	                    resultsTable[tableRowIndex++] = row;
	                }
	            }
	        }
	        printTable(resultsTable);
	    }
	    // Çıktı tablosunu formatlayan yardımcı metot
	    private void printTable(String[] resultsTable) {
	        System.out.println("\n\n=========================================================================================================================");
	        System.out.println("                                               TABLE 1: PERFORMANCE MATRIX                                               ");
	        System.out.println("=========================================================================================================================");
	        System.out.println("| Load   | Hash | Coll | Collision       | Indexing       | Avg Search    | Min Search    | Max Search    |");
	        System.out.println("| Factor | Func | Hand | Count           | Time (ms)      | Time (ns)     | Time (ns)     | Time (ns)     |");
	        System.out.println("|--------|------|------|-----------------|----------------|---------------|---------------|---------------|");
	        
	        for (String row : resultsTable) {
	            System.out.println(row);
	        }
	        System.out.println("=========================================================================================================================\n");
	    }
	    // İnteraktif arama konsolu
	    public void startInteractiveSearch() {
	        if (lastIndex == null) return;
	        Scanner scanner = new Scanner(System.in);
	        System.out.println("Arama moduna geçildi. Aramak istediğiniz kelimeyi yazın (Çıkmak için 'q'):");
	        while (true) {
	            System.out.print("\n> Search: ");
	            String query = scanner.nextLine().trim();
	            if (query.equalsIgnoreCase("q")) {
	                System.out.println("Program sonlandırıldı.");
	                break;
	            }
	            if (!query.isEmpty()) {
	                lastIndex.printSearchResult(lastIndex.search(query));
	            }
	        }
	        scanner.close();
	    }
	

}
