import java.util.Scanner;

public class HN_KS24_CNTT1_PhamVietQuan_007_Cau1_chuanhoachuoi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập chuỗi ngẫu nhiên: ");
        String s = sc.nextLine();
        s = s.trim();
        StringBuilder sb = new StringBuilder("Chuỗi sau khi chuẩn hoá: ");
        boolean space = false;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == ' ') {
                if (!space) {
                    sb.append(c);
                    space = true;
                }
            } else {
                sb.append(c);
                space = false;
            }
        }
        s = sb.toString().toLowerCase();
        sb = new StringBuilder();
        boolean capitalize = true;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (capitalize && c != ' ') {
                sb.append(Character.toUpperCase(c));
                capitalize = false;
            } else {
                sb.append(c);
            }
            if (c == ' ') {
                capitalize = true;
            }
        }
        System.out.println(sb.toString());
    }
}
