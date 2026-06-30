package controller;

import Dao.CourseDao;
import model.Course;
import view.CourseForm;

import java.util.List;
import javax.swing.table.DefaultTableModel;

public class CourseController {

    private final CourseDao dao = new CourseDao();

    public List<Course> getAllCourses() {
        return dao.getAllCourses();
    }

    public boolean insertCourse(Course course) {
        return dao.insertCourse(course);
    }

    public boolean updateCourse(Course course) {
        return dao.updateCourse(course);
    }

    public boolean deleteCourse(String code) {
        return dao.deleteCourse(code);
    }

    // TAMBAHKAN INI
    public void isiTabel(CourseForm form) {

        DefaultTableModel model =
                (DefaultTableModel) form.getTabelCourse().getModel();

        model.setRowCount(0);

        List<Course> courses = dao.getAllCourses();

        int no = 1;
        for (Course c : courses) {
            model.addRow(new Object[]{
                no++,
                c.getName(),
                c.getCode(),
                c.getSks(),
                c.getSemester()
            });
        }
    }
}