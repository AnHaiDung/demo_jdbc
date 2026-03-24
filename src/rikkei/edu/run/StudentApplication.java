package rikkei.edu.run;

import rikkei.edu.business.service.IStudentService;
import rikkei.edu.business.service.StudentServiceImpl;
import rikkei.edu.model.Student;
import rikkei.edu.util.InputMethod;
import rikkei.edu.validate.ShopValidate;

import java.util.List;

public class StudentApplication {
    private static final IStudentService studentService = new StudentServiceImpl();

    public static void main(String[] args) {
        while (true) {
            System.out.println(ShopValidate.ANSI_CYAN + "================= QUẢN LÝ SINH VIÊN =================" + ShopValidate.ANSI_RESET);
            System.out.println("1. Hiển thị danh sách sinh viên");
            System.out.println("2. Thêm mới sinh viên");
            System.out.println("3. Sửa thông tin sinh viên");
            System.out.println("4. Xóa sinh viên");
            System.out.println("5. Thoát");
            System.out.print("Chọn chức năng: ");

            int choice = InputMethod.getInteger();
            switch (choice) {
                case 1:
                    displayAllStudents();
                    break;
                case 2:
                    addNewStudent();
                    break;
                case 3:
                    updateStudent();
                    break;
                case 4:
                    deleteStudent();
                    break;
                case 5:
                    System.out.println(ShopValidate.ANSI_GREEN + "Cảm ơn bạn đã sử dụng phần mềm!" + ShopValidate.ANSI_RESET);
                    System.exit(0);
                default:
                    System.out.println(ShopValidate.ANSI_RED + "Lựa chọn không hợp lệ!" + ShopValidate.ANSI_RESET);
            }
        }
    }

    private static void displayAllStudents() {
        List<Student> list = studentService.getAllStudents();
        if (list.isEmpty()) {
            System.out.println(ShopValidate.ANSI_YELLOW + "Danh sách trống!" + ShopValidate.ANSI_RESET);
        } else {
            printTableHeader();
            list.forEach(Student::displayData);
            printTableFooter();
        }
    }

    private static void addNewStudent() {
        Student s = new Student();
        // Truyền list hiện tại vào để check trùng ID
        s.inputData(studentService.getAllStudents());
        if (studentService.addNewStudent(s)) {
            System.out.println(ShopValidate.ANSI_GREEN + "Thêm mới thành công!" + ShopValidate.ANSI_RESET);
        } else {
            System.err.println("Thêm mới thất bại!");
        }
    }

    private static void updateStudent() {
        System.out.print("Nhập mã sinh viên cần sửa: ");
        String id = InputMethod.getString();
        Student s = studentService.findById(id);
        if (s == null) {
            System.err.println("Không tìm thấy sinh viên mã: " + id);
            return;
        }
        System.out.println("Thông tin cũ: ");
        s.displayData();

        System.out.println("Nhập thông tin mới:");
        s.inputData(studentService.getAllStudents());
        if (studentService.updateStudent(s)) {
            System.out.println(ShopValidate.ANSI_GREEN + "Cập nhật thành công!" + ShopValidate.ANSI_RESET);
        }
    }

    private static void deleteStudent() {
        System.out.print("Nhập mã sinh viên cần xóa: ");
        String id = InputMethod.getString();
        if (studentService.deleteStudent(id)) {
            System.out.println(ShopValidate.ANSI_GREEN + "Xóa thành công!" + ShopValidate.ANSI_RESET);
        } else {
            System.err.println("Xóa thất bại (Mã không tồn tại)!");
        }
    }

    private static void printTableHeader() {
        System.out.println("+------------+---------------------------+-----------------+------------+-----------------+---------------------------+");
        System.out.printf("| %-10s | %-25s | %-15s | %-10s | %-15s | %-25s |\n",
                "Mã SV", "Họ Tên", "Ngày Sinh", "Giới Tính", "Số Điện Thoại", "Email");
        System.out.println("+------------+---------------------------+-----------------+------------+-----------------+---------------------------+");
    }

    private static void printTableFooter() {
        System.out.println("+------------+---------------------------+-----------------+------------+-----------------+---------------------------+");
    }
}