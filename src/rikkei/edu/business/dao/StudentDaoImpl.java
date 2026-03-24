package rikkei.edu.business.dao;

import rikkei.edu.model.Gender;
import rikkei.edu.model.Student;
import rikkei.edu.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDaoImpl implements IStudentDao{
    private Student mapToStudent(ResultSet resultSet) throws SQLException {
        return new Student(
                resultSet.getString("student_id"),
                resultSet.getString("full_name"),
                resultSet.getDate("dob").toLocalDate(),
                Gender.valueOf(resultSet.getString("gender")),
                resultSet.getString("phone"),
                resultSet.getString("email")
        );
    }
    @Override
    public List<Student> findAll() {
        List<Student> list = new ArrayList<>();
        String sql = """
                SELECT * FROM student
                """;

        try (Connection conn = DBConnection.openConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(mapToStudent(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public Student findById(String id) {
        String sql = "SELECT * FROM student WHERE student_id = ?";
        try (Connection conn = DBConnection.openConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return mapToStudent(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean insert(Student s) {
        String sql = "INSERT INTO student (student_id, full_name, dob, gender, phone, email) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.openConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, s.getStudentId());
            pstmt.setString(2, s.getFullName());
            pstmt.setDate(3, Date.valueOf(s.getDob()));
            pstmt.setString(4, s.getGender().name());
            pstmt.setString(5, s.getPhone());
            pstmt.setString(6, s.getEmail());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean update(Student student) {
        String sql = "UPDATE student SET full_name = ?, dob = ?, gender = ?, phone = ?, email = ? WHERE student_id = ?";
        try (Connection conn = DBConnection.openConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, student.getFullName());
            pstmt.setDate(2, Date.valueOf(student.getDob()));
            pstmt.setString(3, student.getGender().name());
            pstmt.setString(4, student.getPhone());
            pstmt.setString(5, student.getEmail());
            pstmt.setString(6, student.getStudentId());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean delete(String id) {
        String sql = "DELETE FROM student WHERE student_id = ?";
        try (Connection conn = DBConnection.openConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
