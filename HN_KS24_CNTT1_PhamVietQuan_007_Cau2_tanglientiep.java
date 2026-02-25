import java.util.Scanner;

public class HN_KS24_CNTT1_PhamVietQuan_007_Cau2_tanglientiep {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập vào số lượng phần tử của mảng: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Nhập vào phần tử của mảng");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int maxLen = 1;
        int currLen = 1;
        int endIndex = 0;

        for (int i = 1; i < n; i++) {
            if (a[i] > a[i - 1]) {
                currLen++;
            } else {
                currLen = 1;
            }
            if (currLen > maxLen) {
                maxLen = currLen;
                endIndex = i;
            }
        }

        System.out.println("Độ dài: " + maxLen);
        System.out.print("Dãy phần tử tăng liên tiếp dài nhất: ");
        for (int i = endIndex - maxLen + 1; i <= endIndex; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
