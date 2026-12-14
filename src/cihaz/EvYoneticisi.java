package cihaz;

import hata.AsiriYukException;
import java.util.Arrays;

public class EvYoneticisi {
    private static final int AZAMI_CIHAZ_SAYISI = 20;

    private final Cihaz[] cihazlar;
    private int cihazSayisi;

    public EvYoneticisi() {
        this.cihazlar = new Cihaz[AZAMI_CIHAZ_SAYISI];
        this.cihazSayisi = 0;
    }

    public void cihazEkle(Cihaz cihaz) {
        if (cihaz == null) {
            throw new IllegalArgumentException("Eklenecek cihaz null olamaz.");
        }
        if (cihazSayisi >= cihazlar.length) {
            throw new IllegalArgumentException(
                    "Cihaz listesi dolu (en fazla " + cihazlar.length + " cihaz eklenebilir).");
        }
        for (int indeks = 0; indeks < cihazSayisi; indeks++) {
            if (cihazlar[indeks].equals(cihaz)) {
                throw new IllegalArgumentException(
                        cihaz.getSeriNo() + " seri numaralı cihaz zaten kayıtlı.");
            }
        }
        cihazlar[cihazSayisi] = cihaz;
        cihazSayisi++;
    }

    public void cihazAc(String seriNo) throws AsiriYukException {
        Cihaz hedefCihaz = null;
        for (int indeks = 0; indeks < cihazSayisi; indeks++) {
            if (cihazlar[indeks].getSeriNo().equals(seriNo)) {
                hedefCihaz = cihazlar[indeks];
                break;
            }
        }
        if (hedefCihaz == null) {
            throw new IllegalArgumentException(seriNo + " seri numaralı cihaz bulunamadı.");
        }
        if (hedefCihaz.acikMi()) {
            return;
        }
        int yeniToplamGuc = acikCihazlarinToplamGucu() + hedefCihaz.getGucWatt();
        if (yeniToplamGuc > Cihaz.AZAMI_TOPLAM_GUC) {
            throw new AsiriYukException(
                    hedefCihaz.getSeriNo() + " " + hedefCihaz.getAd()
                    + " açılamadı: toplam güç " + yeniToplamGuc + " W olacak, sınır "
                    + Cihaz.AZAMI_TOPLAM_GUC + " W.");
        }
        hedefCihaz.ac();
    }

    public int acikCihazlarinToplamGucu() {
        int toplamGuc = 0;
        for (int indeks = 0; indeks < cihazSayisi; indeks++) {
            if (cihazlar[indeks].acikMi()) {
                toplamGuc += cihazlar[indeks].getGucWatt();
            }
        }
        return toplamGuc;
    }

    public void gucuneGoreSiraliYazdir() {
        Cihaz[] kopya = Arrays.copyOf(cihazlar, cihazSayisi);
        Arrays.sort(kopya);
        for (Cihaz cihaz : kopya) {
            System.out.println(cihaz);
        }
    }

    public void sicaklikAyarlanabilenleriYazdir() {
        for (int indeks = 0; indeks < cihazSayisi; indeks++) {
            if (cihazlar[indeks] instanceof SicaklikAyarlanabilir) {
                System.out.println(cihazlar[indeks]);
            }
        }
    }
}
