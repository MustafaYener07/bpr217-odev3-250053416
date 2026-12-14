package cihaz;

public interface Zamanlanabilir {
    void zamanla(int dakika);
    int getKalanDakika();

    default String zamanlayiciDurumu() {
        int kalanDakika = getKalanDakika();
        if (kalanDakika == 0) {
            return "Zamanlayıcı kurulu değil";
        }
        return kalanDakika + " dk sonra kapanacak";
    }
}
