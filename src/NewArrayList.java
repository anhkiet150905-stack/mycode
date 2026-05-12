import java.util.ArrayList;

public class NewArrayList extends ArrayList<Student> {
    
    // Thêm sinh viên vào danh sách
    public void addStudent(Student student) {
        this.add(student);
    }

    // Lấy sinh viên theo vị trí (index)
    public Student getStudent(int index) {
        return this.get(index);
    }

    // In ra toàn bộ sinh viên trong danh sách
    public void printStudents() {
        int size = this.size();
        for (int i = 0; i < size; ++i) {
            Student student = this.get(i);
            System.out.println(student.toString());
        }
    }
}
