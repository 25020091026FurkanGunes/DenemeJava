 
package biletislemleri;
public class Rezervasyon {
    private String yolcuAdSoyad;
    private String tcKimlikNo;
    private String nereden;
    private String nereye;
    private String tarih;
    private String koltukNo;
    private boolean satinAlindiMi;
    private double ucret;
    private boolean checkInDurumu;

    public Rezervasyon(String yolcuAdSoyad, String tcKimlikNo, String nereden,
                       String nereye, String tarih, String koltukNo,
                       boolean satinAlindiMi, double ucret) {
        this.yolcuAdSoyad = yolcuAdSoyad;
        this.tcKimlikNo = tcKimlikNo;
        this.nereden = nereden;
        this.nereye = nereye;
        this.tarih = tarih;
        this.koltukNo = koltukNo;
        this.satinAlindiMi = satinAlindiMi;
        this.ucret = ucret;
        this.checkInDurumu = false;
    }

    public String getYolcuAdSoyad() { return yolcuAdSoyad; }
    public String getTcKimlikNo() { return tcKimlikNo; }
    public String getNereden() { return nereden; }
    public String getNereye() { return nereye; }
    public String getTarih() { return tarih; }
    public String getKoltukNo() { return koltukNo; }
    public boolean isSatinAlindiMi() { return satinAlindiMi; }
    public void setSatinAlindiMi(boolean satinAlindiMi) { this.satinAlindiMi = satinAlindiMi; }
    public double getUcret() { return ucret; }
    public void setUcret(double ucret) { this.ucret = ucret; }
    public boolean isCheckInDurumu() { return checkInDurumu; }
    public void setCheckInDurumu(boolean checkInDurumu) { this.checkInDurumu = checkInDurumu; }
}