package com.example.ex03.service;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

// Khai báo rõ tên Bean là "taskService" để SpEL (@PreAuthorize) có thể tìm và gọi chính xác
@Service("taskService")
public class TaskService {

    // Giả lập cơ sở dữ liệu lưu trữ Tác vụ (Task)
    // Cấu trúc: Map<Mã_Task, Username_người_tạo>
    private final Map<UUID, String> taskDatabase = new HashMap<>();

    public TaskService() {
        // Khởi tạo một vài dữ liệu giả (Mock Data) để bạn có thể test API ngay
        // Ví dụ: Tạo 1 UUID ngẫu nhiên và gán cho user tên là "dev_hoang"
        UUID sampleTaskId1 = UUID.fromString("550e8400-e29b-41d4-a716-446655440000");
        taskDatabase.put(sampleTaskId1, "dev_hoang");

        UUID sampleTaskId2 = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");
        taskDatabase.put(sampleTaskId2, "qa_linh");
    }

    /**
     * Phương thức kiểm tra xem user hiện tại có phải là người sở hữu/tạo ra task hay không.
     * Được gọi bởi @PreAuthorize trong hàm updateTaskStatus.
     *
     * @param taskId ID của tác vụ
     * @param username Tên đăng nhập của người dùng đang gửi request
     * @return boolean (true nếu trùng khớp)
     */
    public boolean isTaskOwner(UUID taskId, String username) {
        // Trong thực tế: return taskRepository.findById(taskId).get().getOwner().equals(username);
        String owner = taskDatabase.get(taskId);
        return owner != null && owner.equals(username);
    }

    /**
     * Phương thức lấy ra tên username của người đã tạo task.
     * Được gọi bởi @PreAuthorize trong hàm deleteTask.
     *
     * @param taskId ID của tác vụ
     * @return String (username của người tạo task)
     */
    public String getTaskCreator(UUID taskId) {
        // Trong thực tế: return taskRepository.findById(taskId).get().getCreatedBy();
        return taskDatabase.get(taskId);
    }

    // --- Các phương thức nghiệp vụ thông thường khác ---

    /**
     * Hàm dùng để lưu một Task mới vào hệ thống (Dùng cho PO khi tạo task)
     */
    public void createNewTask(UUID taskId, String creatorUsername) {
        taskDatabase.put(taskId, creatorUsername);
    }
}