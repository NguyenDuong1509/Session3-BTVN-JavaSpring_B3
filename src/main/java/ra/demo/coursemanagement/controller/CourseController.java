package ra.demo.coursemanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.demo.coursemanagement.model.entity.Course;
import ra.demo.coursemanagement.model.response.ApiResponse;
import ra.demo.coursemanagement.service.CourseService;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseService courseService;

    @Autowired
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Course>>> getAllCourses() {
        List<Course> data = courseService.getAllCourses();
        return ResponseEntity.ok(new ApiResponse<>(true, "Lấy danh sách khóa học thành công", data));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> getCourseById(@PathVariable Long id) {
        Course course = courseService.getCourseById(id);
        if (course == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Không tìm thấy khóa học", null));
        }
        return ResponseEntity.ok(new ApiResponse<>(true, "Lấy thông tin thành công", course));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Course>> createCourse(@RequestBody Course course) {
        if (course.getTitle() == null || course.getTitle().isBlank()
                || course.getStatus() == null || course.getStatus().isBlank()
                || course.getInstructorId() == null) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, "Dữ liệu đầu vào không hợp lệ", null));
        }
        Course created = courseService.createCourse(course);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(true, "Thêm mới thành công", created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> updateCourse(@PathVariable Long id, @RequestBody Course course) {
        if (course.getTitle() == null || course.getTitle().isBlank()
                || course.getStatus() == null || course.getStatus().isBlank()
                || course.getInstructorId() == null) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, "Dữ liệu đầu vào không hợp lệ", null));
        }
        Course updated = courseService.updateCourse(id, course);
        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Không tìm thấy khóa học để cập nhật", null));
        }
        return ResponseEntity.ok(new ApiResponse<>(true, "Cập nhật thành công", updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> deleteCourseById(@PathVariable Long id) {
        Course deleted = courseService.deleteCourseById(id);
        if (deleted == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Không tìm thấy khóa học để xóa", null));
        }
        return ResponseEntity.ok(new ApiResponse<>(true, "Xóa thành công", deleted));
    }
}
