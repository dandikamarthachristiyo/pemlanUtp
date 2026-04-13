public class VIP extends Member {
    
    public VIP(String id, String nama) {
        super(id, nama);
    }

    @Override
    public String getTipe() {
        return "VIP";
    }

    @Override
    public int hitungPembayaran(int hargaDasar, int sesi) {
        int diskonSesi = 0;
        if (sesi > 5) {
            diskonSesi = hargaDasar * 10 / 100;
        }
        
        int diskonMember = hargaDasar * 15 / 100;
        
        int subtotal = hargaDasar - diskonSesi - diskonMember;
        if (subtotal < 0) subtotal = 0;
        
        int pajak = subtotal * 5 / 100;
        return subtotal + pajak;
    }
}