Trong trường hợp:

"Chỉ người tạo ra một tác vụ mới được phép xóa tác vụ đó"

nên ưu tiên sử dụng @PreAuthorize thay vì @Secured.

So sánh @Secured và @PreAuthorize
@Secured	                                         @PreAuthorize
Chỉ kiểm tra ROLE	                             Kiểm tra ROLE + biểu thức SpEL
Không truy cập được tham số phương thức	         Truy cập được tham số phương thức
Không gọi được service để kiểm tra dữ liệu	     Có thể gọi service/bean
Đơn giản	                                     Linh hoạt, mạnh hơn

Ví dụ:

@Secured("ROLE_PO")

Chỉ kiểm tra người dùng có role PO hay không.

Trong khi:

@PreAuthorize("@taskService.isTaskOwner(#taskId, authentication.name)")

có thể:

Lấy giá trị taskId
Lấy username đang đăng nhập
Gọi service kiểm tra trong database

=> Đây chính là yêu cầu của bài toán.

Kết luận

Với các quy tắc:

Chủ sở hữu task
Người tạo task
So sánh username với dữ liệu trong DB

thì @PreAuthorize là lựa chọn bắt buộc và phù hợp nhất.