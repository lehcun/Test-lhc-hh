import java.util.Scanner;

public class BaiTap1 {
    public static void main(String[] args) {
        System.out.println("Nguyen Ngoc Hoang Ha");
        System.out.println("Hien tai 21 tuoi");
        System.out.println("Toi dang hoc Java");
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so thu nhat: ");
        int a = sc.nextInt();
        System.out.print("Nhap so thu hai: ");
        int b = sc.nextInt(); 
        System.out.print("Nhap so thu ba: ");
        int c = sc.nextInt();
        System.out.println("Tong cua "+a+", "+b+" va "+c+" la: "+(a+b+c));
        sc.close();

        System.out.println("Tong:"+(a+b));
        System.out.println("Hieu:"+(a-b));
        System.out.println("Nhan:"+(a*b));
        System.out.println("Chia:"+((int)a/b));
    }
}
