public class Reguler extends Member {
    
    public Reguler(String id, String nama) {
        super(id, nama); 
    }

    @Override
    public String getTipe() {
        return "REGULER";
    }

    @Override
    public int hitungPembayaran(int hargaDasar, int sesi) {
        int diskonSesi = 0;
        if (sesi > 5) {
            diskonSesi = hargaDasar * 10 / 100;
        }
        
        int subtotal = hargaDasar - diskonSesi;
        if (subtotal < 0) subtotal = 0;
        
        int pajak = subtotal * 5 / 100;
        return subtotal + pajak;
    }
}