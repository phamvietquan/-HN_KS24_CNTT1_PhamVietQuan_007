import java.util.Scanner;

public class HN_KS24_CNTT1_PhamVietQuan_007_Cau2_loaibotrung {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Nhập số lượng phần tử của mảng: ");
            int n = sc.nextInt();

            if (n <= 0) {
                System.out.println("Lỗi: Số lượng phần tử không thể nhỏ hơn 0");
                return;
            }

            int[] a = new int[n];
            System.out.println("Nhâp vào phần tử của mảng");
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            for (int i = 0; i < n; i++) {
                int  count = 0;
                for (int j = 0; j < n; j++) {
                    if (a[i] == a[j]) {
                        count ++;
                    }
                }

                if (count == 1) {
                    System.out.print(a[i] + " ");
                }
            }
        }
    }
