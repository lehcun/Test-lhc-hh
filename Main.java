import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        System.out.println("Dong 1");
        System.out.println("Dong 2");
        System.out.println("Dong 3");
        int diem = 10;
        System.out.println("Diem cua ban la: " + diem);

        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so thu nhat: ");
        int a = sc.nextInt();
        System.out.print("Nhap so thu hai: ");
        int b = sc.nextInt();
        int tong = a + b;
        System.out.println("Tong cua"+a+" va "+b+" la: "+tong);
        sc.close();
    }
}
