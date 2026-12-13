import java.util.Scanner;
public class diemtb {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap diem mon 1: ");
        double diem1 = sc.nextDouble();
        System.out.print("Nhap diem mon 2: ");
        double diem2 = sc.nextDouble();
        System.out.print("Nhap diem mon 3: ");
        double diem3 = sc.nextDouble();

        double diemTB = (diem1 + diem2 + diem3) / 3;
        System.out.println("Diem trung binh cua ban la: " + diemTB);
    }
}
