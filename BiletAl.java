 package biletislemleri;

 import java.util.Date;
    public class BiletAl {
        
    private int adet;
    private Date gun=new Date();;
    private int koltukNo;
    
    public BiletAl() {
    
    }

    public BiletAl(int adet, Date gun, int koltukNo) {
        this.adet = adet;
        this.gun = gun;
        this.koltukNo=koltukNo;
   }
 
    public int getAdet() {
        return adet;
    }
 
    public void setAdet(int adet) {
        this.adet = adet;
    }
 
    public Date getGun() {
        return gun;
    }
 
    public void setGun(Date gun) {
        this.gun = gun;
    }
  
    public int getKoltukNo() {
        return koltukNo;
    }
 
    public void setKoltukNo(int koltukNo) {
        this.koltukNo = koltukNo;
    }
 
    }
