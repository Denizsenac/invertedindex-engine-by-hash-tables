package inverted_index_by_using_hashtable;

public class Main {

    public static void main(String[] args) {
        System.out.println("At the first step you'll see performance test, then searching engine will be started:))) \n");

        try {
            PerformanceMonitor monitor = new PerformanceMonitor();
            monitor.runPerformanceMatrix();
            monitor.startInteractiveSearch();
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid argument error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
        }
    }
}