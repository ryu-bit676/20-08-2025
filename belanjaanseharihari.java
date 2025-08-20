import java.util.Scanner;

public class belanjaanseharihari {
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
        System.out.println("masukan nama barang:");
        String barang = input.nextLine();
        System.out.println("masukan harga barang:");
        int harga = input.nextInt();
        System.out.println("jumblah barang:");
        int jumblah = input.nextInt();
        System.out.println("masukan uang :");
        int uang = input.nextInt();

        int kali = harga*jumblah;
        int pengurangan = uang-kali;

        System.out.println("nama barang:" + barang);
        System.out.println("harga barang:" + harga);
        System.out.println("jumblah barang:" + jumblah);
        System.out.println("total harga:" + kali);
        System.out.println("bayar:" + uang);
        System.out.println("kembalian:" + pengurangan);


        



       

       
        
    


;


    }
    
}