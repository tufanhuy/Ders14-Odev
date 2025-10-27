import java.util.List;

public class Main {
    public static void main(String[] args) {
        // --- 1) GenericValue kullanımı ---
        GenericValue<String> g1 = new GenericValue<>("Merhaba");
        g1.printValue(); // String değer: Merhaba

        GenericValue<Integer> g2 = new GenericValue<>(42);
        g2.printValue(); // Integer değer: 42

        GenericValue<Double> g3 = new GenericValue<>(3.14);
        g3.printValue(); // Genel değer: 3.14

        // --- 2) & 3) findFirstMatch metodu kullanımı ---
        List<Integer> sayilar = List.of(3, 8, 15, 16, 23, 42);

        Object sonuc1 = Finder.findFirstMatch(sayilar, s -> s > 10);
        System.out.println("10'dan büyük ilk sayı: " + sonuc1); // 15

        Object sonuc2 = Finder.findFirstMatch(sayilar, s -> s > 100);
        System.out.println("100'den büyük ilk sayı: " + sonuc2); // -1

        List<String> kelimeler = List.of("elma", "armut", "muz", "çilek");

        Object sonuc3 = Finder.findFirstMatch(kelimeler, k -> k.startsWith("ç"));
        System.out.println("Ç ile başlayan ilk kelime: " + sonuc3); // çilek

        Object sonuc4 = Finder.findFirstMatch(kelimeler, k -> k.length() > 10);
        System.out.println("Uzunluğu >10 olan ilk kelime: " + sonuc4); // -1
    }
}