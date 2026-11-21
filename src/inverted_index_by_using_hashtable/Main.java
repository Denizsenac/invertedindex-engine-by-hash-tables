package inverted_index_by_using_hashtable;

public class Main {

    public static void main(String[] args) {
    	
        System.out.println("Arama Motoru ve Performans Testi Başlatılıyor...\n");

        PerformanceMonitor monitor = new PerformanceMonitor();
        
        // 1. Table 1 için 8 senaryoyu test et ve tabloyu bas
        monitor.runPerformanceMatrix();

        
        // 2. Mülakat için arama modunu aç
        monitor.startInteractiveSearch();
    }
}