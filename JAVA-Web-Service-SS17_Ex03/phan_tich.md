Phần 1 - Phân tích logic: Lựa chọn @Secured hay @PreAuthorize?
Đối với yêu cầu "chỉ người tạo ra một tác vụ mới được phép xóa tác vụ đó", bắt buộc phải sử dụng @PreAuthorize. Dưới đây là sự khác biệt và lý do lựa chọn:

@Secured: Đây là annotation cơ bản dùng để kiểm tra quyền truy cập dựa trên danh sách các Roles cụ thể (ví dụ: ROLE_ADMIN, ROLE_USER). Nó không hỗ trợ các biểu thức logic phức tạp và không thể lấy được giá trị tham số truyền vào hàm (như taskId). Do đó, @Secured hoàn toàn "bất lực" trong việc kiểm tra xem tài nguyên đó có thuộc về người dùng đang đăng nhập hay không.

@PreAuthorize: Hỗ trợ ngôn ngữ biểu thức SpEL (Spring Expression Language) cực kỳ mạnh mẽ. Nhờ SpEL, @PreAuthorize có thể:

Đánh giá các điều kiện logic phức tạp (and, or).

Truy cập trực tiếp vào tham số của phương thức thông qua dấu # (ví dụ: #taskId).

Lấy thông tin người dùng đang đăng nhập (ví dụ: authentication.name).

Đặc biệt: Gọi đến các Bean khác (Service) trong Spring để truy vấn cơ sở dữ liệu ngay trước khi cho phép hàm thực thi (ví dụ: @taskService.isTaskOwner(...)).

Vì nghiệp vụ yêu cầu so sánh username của người đang đăng nhập với thông tin người tạo task lưu trong database thông qua tham số taskId, @PreAuthorize là giải pháp khả thi duy nhất.