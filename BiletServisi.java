/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biletislemleri;

import java.util.ArrayList;

public class BiletServisi {
    public static ArrayList<Rezervasyon> rezervasyonlar = new ArrayList<>();

    static {
         rezervasyonlar.add(new Rezervasyon("Ahmet Yılmaz", "12345678901", "İstanbul", "Ankara", "15.12.2026", "1A", true, 750.0));
        rezervasyonlar.add(new Rezervasyon("Mehmet Demir", "98765432101", "Ankara", "İzmir", "15.12.2026", "2B", false, 850.0));
    }

     public static void rezervasyonEkle(String adSoyad, String tcNo, String nereden, String nereye, String tarih, String koltukNo) {
        Rezervasyon yeni = new Rezervasyon(adSoyad, tcNo, nereden, nereye, tarih, koltukNo, false, 750.0);
        rezervasyonlar.add(yeni);
    }

     public static void dogrudanBiletAl(String adSoyad, String tcNo, String nereden, String nereye, String tarih, String koltukNo, double ucret) {
        Rezervasyon yeni = new Rezervasyon(adSoyad, tcNo, nereden, nereye, tarih, koltukNo, true, ucret);
        rezervasyonlar.add(yeni);
    }

     public static boolean rezervasyonuBileteCevir(int indeks, double ucret) {
        if (indeks >= 0 && indeks < rezervasyonlar.size()) {
            Rezervasyon r = rezervasyonlar.get(indeks);
            if (!r.isSatinAlindiMi()) {
                r.setSatinAlindiMi(true);
                r.setUcret(ucret);
                return true;
            }
        }
        return false;
    }

    public static boolean koltukDoluMu(String nereden, String nereye, String tarih, String koltukNo) {
        for (Rezervasyon r : rezervasyonlar) {
            if (r.getNereden().equals(nereden) && r.getNereye().equals(nereye)
                    && r.getTarih().equals(tarih) && r.getKoltukNo().equals(koltukNo)) {
                return true;
            }
        }
        return false;
    }

    public static boolean checkInYap(int indeks) {
        if (indeks >= 0 && indeks < rezervasyonlar.size()) {
            Rezervasyon r = rezervasyonlar.get(indeks);
            if (r.isSatinAlindiMi() && !r.isCheckInDurumu()) {
                r.setCheckInDurumu(true);
                return true;
            }
        }
        return false;
    }
}