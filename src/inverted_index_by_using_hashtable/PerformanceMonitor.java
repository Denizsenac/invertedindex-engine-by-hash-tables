package inverted_index_by_using_hashtable;


import java.util.Scanner;

public class PerformanceMonitor {
	
	
	
	 private String delimiters;
	    private LinearProbingHash<String, Boolean> stopWords;
	    private String[] searchWords;
	    private InvertedIndex finalIndex;
	    public PerformanceMonitor() {
	        
	        this.delimiters = FileReader.loadDelimiters("delimiters.txt");
	        this.stopWords = FileReader.loadStopWords("stop_words_en.txt");
	        this.searchWords = FileReader.loadSearchWords("1000.txt");
	    }
	    
	    public void runPerformanceMatrix() {
	        System.out.println("\n****************************************");
	        System.out.println("SHOW IS STARTING WANTED TESTS COMING UP");
	        System.out.println("****************************************\n");
	        double[] loadFactors = {0.5, 0.8};
	        String[] hashFunctions = {"SSF", "PAF"};
	        String[] collisionTypes = {"LP", "DH"};
	        
	        String[] resultsTable = new String[8];
	        int tableRowIndex = 0;
	        for (double lodfactor : loadFactors) 
	        {
	            for (String hashfunction : hashFunctions) 
	            {
	                for (String collisiontype : collisionTypes) 
	                {
	                    
	                    System.out.println("----Testing: [LoadFactor=" + (int)(lodfactor * 100) + "%, Hash=" + hashfunction + ", Collision=" + collisiontype + "] ");
	                    InvertedIndex index = new InvertedIndex(hashfunction, collisiontype, 1000, lodfactor);
	                    this.finalIndex = index;
	                   
	                    long indexingTime = FileReader.indexBBCData("bbc", index, stopWords, delimiters);
	                    System.out.println("Outer Table's word number: " + index.outerTable.size());
	                   
	                    int collisionCount = index.getCollisionCount();
	                    
	                    long totalSearchingTime = 0;
	                    long minimumTime = Long.MAX_VALUE;
	                    long maximumTime = Long.MIN_VALUE;
	                    for (String word : searchWords) {
	                        if (word == null) continue;
	                        long tStart = System.nanoTime();
	                        index.search(word);
	                        long duration = System.nanoTime() - tStart;
	                        
	                        totalSearchingTime += duration;
	                        if (duration < minimumTime ) minimumTime = duration;
	                        if (duration > maximumTime ) maximumTime = duration;
	                    }
	                    double averageTime = (double) totalSearchingTime / searchWords.length;
	                    
	                    
	                    String row = String.format("| a=%-3d%% | %-4s | %-4s | %,15d | %,14d | %,13.2f | %,13d | %,13d |",
	                            (int)(lodfactor * 100), hashfunction, collisiontype, collisionCount, indexingTime, averageTime, minimumTime, maximumTime);
	                    
	                    resultsTable[tableRowIndex++] = row;
	                }
	            }
	        }
	        printTable(resultsTable);
	    }
	    
	    private void printTable(String[] resultsTable) {
	        String separator = "+--------+------+------+-----------------+----------------+---------------+---------------+---------------+";
	        
	        System.out.println("\n");
	        System.out.println("=================================================================================================================");
	        System.out.println("                                           TABLE 1: PERFORMANCE MATRIX                                           ");
	        System.out.println("=================================================================================================================");
	        System.out.println(separator);
	        System.out.println("| Load   | Hash | Coll | Collision       | Indexing       | Avg Search    | Min Search    | Max Search    |");
	        System.out.println("| Factor | Func | Hand | Count           | Time (ms)      | Time (ns)     | Time (ns)     | Time (ns)     |");
	        System.out.println(separator);
	        
	        for (String row : resultsTable) {
	            System.out.println(row);
	        }
	        System.out.println(separator);
	        System.out.println("=================================================================================================================\n");
	    }
	    
	    public void startInteractiveSearch() 
	    {
	        if (finalIndex == null) return;
	        Scanner scanner = new Scanner(System.in);
	        System.out.println("Searching engine activated. Enter what you want to search? If you want to exit, enter 'I wanna exit' ");
	        
	        
	        while (true) 
	        {
	            System.out.print("Search: ");
	            String query = scanner.nextLine().trim();
	            try {
	                if (query.equalsIgnoreCase("I wanna exit")) {
	                    System.out.println("END OF THE SHOW");
	                    break;
	                }
	            } catch (Exception e) {
	                System.err.println("An error occurred while exiting: " + e.getMessage());
	                break;
	            }
	            if (!query.isEmpty()) {
	                finalIndex.printSearchResult(finalIndex.search(query));
	            }
	        }
	        
	        scanner.close();
	    }
	

}
