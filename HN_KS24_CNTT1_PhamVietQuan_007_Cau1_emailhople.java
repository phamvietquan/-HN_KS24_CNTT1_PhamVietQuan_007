import java.util.Scanner;

public class HN_KS24_CNTT1_PhamVietQuan_007_Cau1_emailhople {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập vào một chuỗi: ");
        String s = sc.nextLine();

        if (s.length() == 0) {
            System.out.println("Lỗi: Nội dung nhập bị bỏ trống");
            return;
        }

        if (s.contains(" ")) {
            System.out.println("Email Không hợp lệ");
            return;
        }

        int atCount = 0;
        int atIndex = -1;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '@') {
                atCount++;
                atIndex = i;
            }
        }

        if (atCount != 1 || atIndex == 0 || atIndex == s.length() - 1) {
            System.out.println("Email không họp lệ");
            return;
        }

        boolean hasDot = false;
        for (int i = atIndex + 1; i < s.length(); i++) {
            if (s.charAt(i) == '.') {
                hasDot = true;
                break;
            }
        }

        if (!hasDot) {
            System.out.println("Email không hợp lệ");
        } else {
            System.out.println("Email hợp lệ");
        }
    }
}
