import java.util.Scanner;

public class HN_KS24_CNTT1_PhamVietQuan_007_Cau3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập vào chuỗi thứ nhất: ");
        String s1 = sc.nextLine().replace("","").toLowerCase();
        System.out.print("Nhập vào chuỗi thứ hai: ");
        String s2 = sc.nextLine().replace("", "").toLowerCase();
        if (s1.length() != s2.length()){
            System.out.println("Hai chuỗi không phải là Anagram ");
            return;
        }
    }
}

