import cihaz.*;
import hata.*;

public class Main {
    public static void main(String[] args) {
        // 1. Program başlık satırı
        System.out.println("BPR217 Ödev 3 | Mustafa Yener Şahin | 250053416");
        System.out.println();

        
        EvYoneticisi evYoneticisi = new EvYoneticisi();

        AkilliLamba salonLambasi = new AkilliLamba("AE-0001", "Tavan Lambası", 15);
        AkilliLamba calismaLambasi = new AkilliLamba("AE-0002", "Masa Lambası", "Çalışma Odası", 12);
        Klima salonKlimasi = new Klima("AE-0003", "Salon Kliması", 1200);
        Klima yatakOdasiKlimasi = new Klima("AE-0004", "Yatak Odası Kliması", "Yatak Odası", 950);
        CamasirMakinesi camasirMakinesi = new CamasirMakinesi("AE-0005", "Çamaşır Makinesi", "Banyo", 1100);
        Firin mutfakFirini = new Firin("AE-0006", "Ankastre Fırın", "Mutfak", 1800);

        evYoneticisi.cihazEkle(salonLambasi);
        evYoneticisi.cihazEkle(calismaLambasi);
        evYoneticisi.cihazEkle(salonKlimasi);
        evYoneticisi.cihazEkle(yatakOdasiKlimasi);
        evYoneticisi.cihazEkle(camasirMakinesi);
        evYoneticisi.cihazEkle(mutfakFirini);

        camasirMakinesi.zamanla(45);

        System.out.println("=== Kayıtlı Cihazlar ===");
        System.out.println("Oluşturulan toplam cihaz sayısı (static): " + Cihaz.getOlusturulanCihazSayisi());
        System.out.println("Kısa yapıcı oda kontrolü: " + salonLambasi.getAd() + " -> " + salonLambasi.getOda());
        System.out.println("Çamaşır makinesi zamanlayıcı: " + camasirMakinesi.zamanlayiciDurumu());
        System.out.println("Fırın zamanlayıcı: " + mutfakFirini.zamanlayiciDurumu());

        
        System.out.println();
        System.out.println("=== Aynı Seri Numarası, == ve equals ===");
        AkilliLamba ayniSeriLamba = new AkilliLamba("AE-0001", "Koridor Lambası", "Koridor", 10);
        System.out.println("salonLambasi == ayniSeriLamba     : " + (salonLambasi == ayniSeriLamba));
        System.out.println("salonLambasi.equals(ayniSeriLamba): " + salonLambasi.equals(ayniSeriLamba));
        try {
            evYoneticisi.cihazEkle(ayniSeriLamba);
        } catch (IllegalArgumentException hata) {
            System.out.println("Ekleme reddedildi: " + hata.getMessage());
        }


        System.out.println();
        System.out.println("=== Cihazları Açma ve Aşırı Yük Kontrolü (Sınır: " + Cihaz.AZAMI_TOPLAM_GUC + " W) ===");
        String[] acilacakSeriNolar = {"AE-0001", "AE-0002", "AE-0003", "AE-0004", "AE-0005", "AE-0006"};
        for (String seriNo : acilacakSeriNolar) {
            try {
                evYoneticisi.cihazAc(seriNo);
                System.out.println(seriNo + " açıldı. Toplam açık güç: "
                        + evYoneticisi.acikCihazlarinToplamGucu() + " W");
            } catch (AsiriYukException hata) {
                System.out.println("Aşırı yük hatası: " + hata.getMessage());
            }
        }

        
        System.out.println();
        System.out.println("=== Klima Sıcaklık Ayarı ve finally Testi ===");
        salonKlimasi.kapat();
        try {
            salonKlimasi.sicaklikAyarla(22);
            System.out.println("Klima sıcaklığı ayarlandı: " + salonKlimasi.getSicaklik() + " °C");
        } catch (CihazKapaliException hata) {
            System.out.println("Cihaz kapalı hatası: " + hata.getMessage());
        } finally {
            System.out.println("İşlem günlüğe yazıldı.");
        }

        try {
            evYoneticisi.cihazAc(salonKlimasi.getSeriNo());
            salonKlimasi.sicaklikAyarla(22);
            System.out.println("Klima açıldı ve sıcaklığı ayarlandı: " + salonKlimasi.getSicaklik() + " °C");
        } catch (AsiriYukException | CihazKapaliException hata) {
            System.out.println("Klima işlem hatası: " + hata.getMessage());
        } finally {
            System.out.println("İşlem günlüğe yazıldı.");
        }

        
        System.out.println();
        System.out.println("=== Geçersiz Parlaklık Testi ===");
        try {
            salonLambasi.setParlaklik(150);
        } catch (GecersizDegerException hata) {
            System.out.println("Geçersiz değer hatası: " + hata.getMessage());
        }

        
        System.out.println();
        System.out.println("=== SicaklikAyarlanabilir Dizisi ile Çok Biçimli Ayar ===");
        System.out.println("-- Sıcaklığı ayarlanabilen cihazlar (instanceof) --");
        evYoneticisi.sicaklikAyarlanabilenleriYazdir();

        System.out.println("-- Tek döngüde sıcaklık ayarlama denemesi --");
        SicaklikAyarlanabilir[] sicaklikCihazlari = {mutfakFirini, salonKlimasi};
        for (SicaklikAyarlanabilir cihaz : sicaklikCihazlari) {
            try {
                cihaz.sicaklikAyarla(21);
                System.out.println("Sıcaklık güncellendi -> " + cihaz);
            } catch (CihazKapaliException hata) {
                System.out.println("Ayar yapılamadı: " + hata.getMessage());
            } catch (GecersizDegerException hata) {
                System.out.println("Geçersiz sıcaklık: " + hata.getMessage());
            }
        }

 
        System.out.println();
        System.out.println("=== Güce Göre Sıralı Cihaz Listesi (Küçükten Büyüğe) ===");
        evYoneticisi.gucuneGoreSiraliYazdir();
    }
}
