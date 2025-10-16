import java.util.Scanner;

public class Day39 {
    public static void main(String[] args) {
        
        Scanner n = new Scanner(System.in);
        
        System.out.println("minuman");
        System.out.println("1. jus jeruk");
        System.out.println("2. es teh");
        System.out.println("3.kopi");
        System.out.print("masukkan nomor pesanan\t:");
        int nomor = n.nextInt();
        
        if (nomor == 1){
            System.out.println("jus jeruk");
        }else if (nomor == 2){
            System.out.println("es teh");
        }else{
            System.out.println("kopi");
        }
    }
    
}
