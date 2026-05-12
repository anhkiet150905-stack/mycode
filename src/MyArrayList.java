
import java.util.ArrayList;

public class MyArrayList extends ArrayList<Student> {

    // Thêm sinh viên vào danh sách
    public void addStudent(Student student) {
        this.add(student); // add() dùng để thêm phần tử vào danh sách
    }

    // Lấy sinh viên theo vị trí (index)
    public Student getStudent(int index) {
        return this.get(index); // get(index) dùng để lấy phần tử theo vị trí
    }

    // In toàn bộ danh sách sinh viên
    public void printStudents() {
        int size = this.size(); // size() dùng để lấy số lượng phần tử
        for (int i = 0; i < size; ++i) {
            Student student = this.get(i); // lấy phần tử tại vị trí i
            System.out.println(student.toString());
        }
    }

    // Tìm sinh viên theo ID
    public Student findStudentById(String id) {
        int size = this.size();
        for (int i = 0; i < size; ++i) {
            Student student = this.get(i);
            // equals() dùng để so sánh chuỗi
            if (student.getId().equals(id)) {
                return student;
            }
        }
        return null; // Trả về null nếu không tìm thấy
    }
    // Lấy sinh viên có GPA cao nhất

    public Student getStudentWithMaxGpa() {
        int size = this.size();
        if (size == 0) {
            return null; // tránh lỗi nếu danh sách rỗng
        }

        // giả định sinh viên đầu tiên có GPA cao nhất
        Student maxGpaStudent = this.get(0);
        for (int i = 1; i < size; ++i) {
            Student student = this.get(i); // sinh viên tại vị trí i
            if (student.getGpa() > maxGpaStudent.getGpa()) {
                maxGpaStudent = student; // cập nhật sinh viên có GPA cao nhất
            }
        }
        return maxGpaStudent;
    }

// Lấy sinh viên có GPA thấp nhất
    public Student getStudentWithMinGpa() {
        int size = this.size();
        if (size == 0) {
            return null; // tránh lỗi nếu danh sách rỗng
        }

        // giả định sinh viên đầu tiên có GPA thấp nhất
        Student minGpaStudent = this.get(0);
        for (int i = 1; i < size; ++i) {
            Student student = this.get(i); // sinh viên tại vị trí i
            if (student.getGpa() < minGpaStudent.getGpa()) {
                minGpaStudent = student; // cập nhật sinh viên có GPA thấp nhất
            }
        }
        return minGpaStudent;
    }

    // Cập nhật GPA của sinh viên theo ID
    public boolean updateGpaById(String id, double newGpa) {
        Student student = findStudentById(id); // tìm sinh viên theo ID
        if (student != null) {
            student.setGpa(newGpa); // cập nhật GPA mới
            return true; // cập nhật thành công
        }
        return false; // không tìm thấy sinh viên
    }
    // Xóa sinh viên theo ID

    public boolean removeStudentById(String id) {
        int size = this.size();
        for (int i = 0; i < size; ++i) {
            // lấy sinh viên tại vị trí i
            Student student = this.get(i);

            // so sánh ID, nếu trùng thì xóa
            if (student.getId().equals(id)) {
                this.remove(i); // xóa sinh viên ở vị trí i
                return true; // xóa thành công
            }
        }
        return false; // không tìm thấy sinh viên cần xóa
    }

    void printStudent() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
