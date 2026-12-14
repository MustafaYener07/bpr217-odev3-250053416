package cihaz;

import hata.GecersizDegerException;
import java.util.Objects;

public abstract class Cihaz implements Comparable<Cihaz> {
    public static final int AZAMI_TOPLAM_GUC = 3500;
    private static int olusturulanCihazSayisi = 0;

    private final String seriNo;
    private final String ad;
    private final String oda;
    private final int gucWatt;
    private boolean acik;

    public Cihaz(String seriNo, String ad, String oda, int gucWatt) {
        if (!seriNoGecerliMi(seriNo)) {
            throw new GecersizDegerException(
                    "Geçersiz seri numarası (" + seriNo + "): \"AE-\" ile başlamalı ve ardından tam 4 rakam gelmelidir.");
        }
        if (ad == null || ad.isBlank()) {
            throw new GecersizDegerException(seriNo + ": cihaz adı boş olamaz.");
        }
        if (oda == null || oda.isBlank()) {
            throw new GecersizDegerException(seriNo + " " + ad + ": oda bilgisi boş olamaz.");
        }
        if (gucWatt < 1 || gucWatt > 3000) {
            throw new GecersizDegerException(
                    seriNo + " " + ad + ": " + gucWatt + " W geçersiz, aralık 1-3000.");
        }

        this.seriNo = seriNo;
        this.ad = ad;
        this.oda = oda;
        this.gucWatt = gucWatt;
        this.acik = false;
        olusturulanCihazSayisi++;
    }

    public Cihaz(String seriNo, String ad, int gucWatt) {
        this(seriNo, ad, "Salon", gucWatt);
    }

    private boolean seriNoGecerliMi(String kontrolSeriNo) {
        if (kontrolSeriNo == null || kontrolSeriNo.length() != 7 || !kontrolSeriNo.startsWith("AE-")) {
            return false;
        }
        for (int indeks = 3; indeks < 7; indeks++) {
            if (!Character.isDigit(kontrolSeriNo.charAt(indeks))) {
                return false;
            }
        }
        return true;
    }

    public static int getOlusturulanCihazSayisi() {
        return olusturulanCihazSayisi;
    }

    public String getSeriNo() {
        return seriNo;
    }

    public String getAd() {
        return ad;
    }

    public String getOda() {
        return oda;
    }

    public int getGucWatt() {
        return gucWatt;
    }

    public void ac() {
        acik = true;
    }

    public void kapat() {
        acik = false;
    }

    public boolean acikMi() {
        return acik;
    }

    @Override
    public boolean equals(Object digerNesne) {
        if (this == digerNesne) {
            return true;
        }
        if (!(digerNesne instanceof Cihaz digerCihaz)) {
            return false;
        }
        return this.seriNo.equals(digerCihaz.seriNo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(seriNo);
    }

    @Override
    public int compareTo(Cihaz digerCihaz) {
        return Integer.compare(this.gucWatt, digerCihaz.gucWatt);
    }

    @Override
    public String toString() {
        String durumMetni = acik ? "Açık" : "Kapalı";
        return seriNo + " | " + ad + " (" + oda + ") | " + gucWatt + " W | " + durumMetni;
    }
}
