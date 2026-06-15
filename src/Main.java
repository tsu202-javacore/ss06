import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // khai báo 1 mảng:
//        Cach 1
//        int[] numbers = new int[5];
//        numbers[0] = 1;
//        numbers[1] = 2;
//        numbers[2] = 3;
//        numbers[3] = 4;
//        numbers[4] = 5;
//
//        System.out.println(numbers[2]);
//        cach 2
//        int[] numbers = {1, 2, 3, 4, 5, 6, 7};
//        System.out.println(numbers[0]);
//        System.out.println(numbers[1]);
//        System.out.println(numbers[2]);
//        System.out.println(numbers[3]);
//        System.out.println(numbers[4]);
//        for (int i = 0; i < numbers.length; i++) {
//            System.out.println(numbers[i]);
//        }
//        for (int i = 4; i >= 0; i--) {
//            System.out.println(numbers[i]);
//        }
//        Thầy muốn in các phân tử đảo ngược
//        khai báo mảng 2 chiều
//        int[][] scores = new int[3][3]
//        row = 3, column = 3
//        int[][] scores = {
//                {7, 8, 9, 10},
//                {0, 1, 2, 3},
//                {4, 5, 6, 7}
//        };
//        System.out.println(scores[1][2]);
//        for (int i = 0; i < scores.length; i++) {
//            for (int j = 0; j < 4; j++) {
//                System.out.print(scores[i][j] + " ");
//            }
//            System.out.println();
//        }
        // Tạo 1 mảng có độ dài là 5
        // Sau đó tiến hành thêm từng sinh viên vào
        Scanner scanner = new Scanner(System.in);

//        String[] students = new String[5];
//        System.out.print("Nhập vào tên sinh viên:");
//        students[0] = scanner.nextLine();
//        for (int i = 0; i < students.length; i++) {
//            System.out.print("Nhập vào tên sinh viên thứ " + (i + 1) + ": ");
//            students[i] = scanner.nextLine();
//        }
//
//        for (int i = 0; i < students.length; i++) {
//            System.out.println("Sinh viên thứ " + (i + 1) + ": " + students[i]);
//        }
//        String[] teachers = { "Thầy Tuấn", "Thầy Hùng", "Thầy Bách", "Thầy Cường", "Thầy Quang" };
//        System.out.print("Nhập vào tên cần tìm: ");
//        String findName = scanner.nextLine();
//
//        boolean found = false; // Chưa tìm thấy
//        // Thầy Cường
//        for (int i = 0; i < teachers.length; i++) { // Thầy Cường
//            if (findName.equals(teachers[i])) {
//                System.out.println("Đã tìm thấy thầy có tên " + findName + " tại vị trí " + i);
//                found = true; // Đã tìm thấy
//                break;
//            }
//        }
//        if (!found) {
//            System.out.println("Không tìm thấy!");
//        }

//        float[] pointStudents = {6.8f, 7.5f, 8.2f, 9.1f, 4.5f, 5.5f}; // lenght = 6 - phần tử cuối là 5
////                              {7.5f, 8.2f, 9.1f, 6.8f, 5.5f, 4.5f}; Vòng lặp i thứ nhất
////                              {8.2f, 9.1f, 7.5f, 6.8f, 5.5f, 4.5f}; Vòng lặp i thứ hai
//
//        System.out.println("Danh sách điểm trước khi sắp xếp");
//        for (int i = 0; i < pointStudents.length; i++) {
//            System.out.print(pointStudents[i] + "  ");
//        }
//        System.out.println("\nDanh sách điểm sau khi sắp xếp");
//        // Thuật toán sắp xếp nổi bọt bubble sort
//        for (int i = 0; i < pointStudents.length - 1; i++) {
//            for (int j = 0; j < pointStudents.length - 1 - i; j++) {
//                if (pointStudents[j] < pointStudents[j + 1]){
//                    float temp = pointStudents[j];
//                    pointStudents[j] = pointStudents[j + 1];
//                    pointStudents[j + 1] = temp;
//                }
//            }
//        }
//        for (int i = 0; i < pointStudents.length; i++) {
//            System.out.print(pointStudents[i] + "  ");
//        }

//        String name = "Tố Hữu"; // Thực chaats biến name đang lưu địa chỉ chứa giá trị "Tố HỮu"
//        String email = new String("QuocTuan@gmail.com");

//        String regex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$"; // Dữ liệu kiểm tra phải là số và có 5 kí tự
//        // 1 -> true; 123 -> false
//        System.out.print("Nhập dữ liệu: ");
//        String input = scanner.nextLine();
//        // kiểm tra xem thử dữ liệu có thỏa mãn định dạng hay không
//        boolean check = input.matches(regex);
//        System.out.println(check);



    }
}