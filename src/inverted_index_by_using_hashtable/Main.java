package inverted_index_by_using_hashtable;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== HASH TABLE TESTİ BAŞLIYOR ===");

        // 1. Tabloyu başlatıyoruz (Başlangıç kapasitesi: 11, Load Factor: 0.5, SSF seçildi)
        // Eğer constructor'ında farklı parametreler varsa onları uygun şekilde gir:
        LinearProbingHash<String, Integer> table = new LinearProbingHash<>(11, 0.5, false);

        // 2. Ekleme (PUT) Testi
        System.out.println("\n--- 1. Eleman Ekleme Testi ---");
        table.put("cat", 1);
        table.put("car", 3);
        table.put("dog", 2);
        table.put("ball", 5);

        System.out.println("Eklenen eleman sayısı (Size): " + table.size());

        // 3. Okuma (GET) Testi
        System.out.println("\n--- 2. Okuma (Get) Testi ---");
        System.out.println("cat -> " + table.get("cat"));
        System.out.println("car -> " + table.get("car"));
        System.out.println("dog -> " + table.get("dog"));
        System.out.println("olmayan_kelime -> " + table.get("olmayan_kelime")); // null dönmeli

        // 4. Güncelleme (Update) Testi
        System.out.println("\n--- 3. Güncelleme Testi ---");
        table.put("cat", 99); // cat'in değerini 99 yapıyoruz
        System.out.println("cat (güncellenmiş olmalı) -> " + table.get("cat"));

        // 5. Silme (REMOVE / Tombstone) Testi
        System.out.println("\n--- 4. Silme (Remove) Testi ---");
        System.out.println("car siliniyor... Silinen değer: " + table.remove("car"));
        System.out.println("car tekrar aranıyor -> " + table.get("car")); // null dönmeli
        System.out.println("car'dan sonraki dog hâlâ bulunabiliyor mu? -> " + table.get("dog")); // 2 dönmeli (zincir kopmamış olmalı)
        System.out.println("Yeni Size: " + table.size());

        // 6. Dinamik Büyüme (RESIZE) Testi
        System.out.println("\n--- 5. Resize (Tablo Büyütme) Testi ---");
        // Kapasite 11, load factor 0.5 olduğu için 5-6 elemandan sonra resize olmalı
        table.put("apple", 10);
        table.put("banana", 20);
        table.put("orange", 30);
        table.put("melon", 40);

        System.out.println("Çok sayıda eleman eklendikten sonra Size: " + table.size());
        System.out.println("Eski elemanlar hâlâ duruyor mu? cat -> " + table.get("cat"));
        System.out.println("Yeni eleman duruyor mu? melon -> " + table.get("melon"));

        System.out.println("\n=== TEST BAŞARIYLA TAMAMLANDI ===");
    }
}