public class MacBook implements Laptop {
    private int levelVolume;
    private boolean statusMenyala;

    public MacBook() {
        this.levelVolume = 30; 
    }

    @Override
    public void powerOn() {
        statusMenyala = true;
        System.out.println("Sistem Menyala: MacBook Pro Siap Digunakan.");
    }

    @Override
    public void powerOff() {
        statusMenyala = false;
        System.out.println("Mematikan sistem MacBook Pro...");
    }

    @Override
    public void volumeUp() {
        if(statusMenyala){
            if(this.levelVolume == MAX_VOL){
                System.out.println("Peringatan: Volume sudah mencapai batas maksimal (100)!");
            } else {
                this.levelVolume += 10;
                System.out.println("Volume saat ini: " + this.getLevelVolume());
            }
        } else {
            System.out.println("Gagal: Anda harus menyalakan laptop terlebih dahulu.");
        }
    }

    @Override
    public void volumeDown() {
        if(statusMenyala){
            if(this.levelVolume == MIN_VOL){
                System.out.println("Peringatan: Volume sudah dibisukan (0).");
            } else {
                this.levelVolume -= 10;
                System.out.println("Volume saat ini: " + this.getLevelVolume());
            }
        } else {
            System.out.println("Gagal: Anda harus menyalakan laptop terlebih dahulu.");
        }
    }

    public int getLevelVolume(){
        return this.levelVolume;
    }
}
