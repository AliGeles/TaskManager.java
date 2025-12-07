import java.util.ArrayList;
import java.util.Scanner;

public class TaskManager {

    private static ArrayList<String> gorevler = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        
        int secim;

        System.out.println("Basit Görev Yöneticisi");

        do {
            menuyuGoster();
            System.out.print("Seçiminizi girin: ");
            
            try {
                secim = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                secim = -1;
            }
            
            islemiGerceklestir(secim);

        } while (secim != 4);
    }

    private static void menuyuGoster() {
        System.out.println("-------------------------");
        System.out.println("1: Yeni Görev Ekle");
        System.out.println("2: Görevleri Listele");
        System.out.println("3: Görev Sil");
        System.out.println("4: Çıkış");
        System.out.println("-------------------------");
    }

    private static void islemiGerceklestir(int secim) {
        switch (secim) {
            case 1:
                gorevEkle();
                break;
            case 2:
                gorevleriListele();
                break;
            case 3:
                gorevSil();
                break;
            case 4:
                System.out.println("Görev yöneticisinden çıkılıyor. Güle güle!");
                scanner.close();
                break;
            default:
                System.out.println("Geçersiz seçim. Lütfen 1 ile 4 arasında bir sayı girin.");
                break;
        }
    }

    private static void gorevEkle() {
        System.out.print("Eklenecek görevi yazın: ");
        String yeniGorev = scanner.nextLine();
        gorevler.add(yeniGorev);
        System.out.println("Görev eklendi: " + yeniGorev);
    }

    private static void gorevleriListele() {
        if (gorevler.isEmpty()) {
            System.out.println("Şu anda bekleyen bir görev bulunmamaktadır.");
            return;
        }

        System.out.println("Mevcut Görevler");
        for (int i = 0; i < gorevler.size(); i++) {
            System.out.println((i + 1) + ". " + gorevler.get(i));
        }
        System.out.println("-------------------------");
    }

    private static void gorevSil() {
        gorevleriListele();

        if (gorevler.isEmpty()) {
            return;
        }

        System.out.print("Silmek istediğiniz görevin numarasını girin: ");
        
        try {
            int silinecekIndex = Integer.parseInt(scanner.nextLine()) - 1;
            
            if (silinecekIndex >= 0 && silinecekIndex < gorevler.size()) {
                String silinenGorev = gorevler.remove(silinecekIndex);
                System.out.println("Görev başarıyla silindi: " + silinenGorev);
            } else {
                System.out.println("Hata: Geçersiz görev numarası.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Hata: Lütfen geçerli bir sayı girin.");
        }
    }
}
