import java.util.Scanner;

public class belanjabuah {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        int pisang =15,jambu =15;
        int JumlahPisangyangdibeli;
        int JumlahJambuyangdibeli;
        double hargaPisang =14500, hargaJambu =10500;
        double total, bayar, kembalian;
        System.out.println("Stock Buah Pisang" + pisang);
        System.out.println("Stock Buah Jambu" + jambu );

        System.out.println("Masukkan Jumlah Pisang Yang ingin Dibeli: ");
        JumlahPisangyangdibeli = input.nextInt();
        System.out.println("Masukkan Jumlah Jambu Yang ingin Dibeli");
        JumlahJambuyangdibeli = input.nextInt();

        total=(pisang*hargaPisang)+(jambu*hargaJambu);
        System.out.println("Jumlah Pisang yang dibeli: "+pisang+
        " dan Jambu : "+jambu);
        System.out.println("Total Pembayaran: "+total);
        System.out.println("Masukkan Pembayaran : ");
        bayar=input.nextDouble();
        kembalian = bayar-total;
        System.out.println("Kembalian anda adalah: "+kembalian);
    }
}
