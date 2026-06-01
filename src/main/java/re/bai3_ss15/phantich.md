# PHẦN 1: PHÂN TÍCH LOGIC

Hiện tại khi truy cập vào đường dẫn `/products`, người dùng có thể xem được danh sách sản phẩm mà không cần đăng nhập. Nguyên nhân là do ứng dụng Spring Boot chưa được tích hợp Spring Security nên không có bất kỳ cơ chế xác thực hay phân quyền nào được áp dụng.

Trong Spring Boot, nếu dự án không bổ sung dependency `spring-boot-starter-security`, tất cả các request gửi đến controller sẽ được xử lý trực tiếp mà không trải qua bước kiểm tra danh tính người dùng. Khi client gửi request đến endpoint `/products`, Spring MVC sẽ ánh xạ request này đến phương thức `getAllProducts()` trong `ProductController` và trả về dữ liệu sản phẩm ngay lập tức.

Điều này đồng nghĩa với việc bất kỳ ai biết URL của hệ thống đều có thể truy cập và xem thông tin sản phẩm trong kho. Hệ thống không kiểm tra người dùng đã đăng nhập hay chưa, cũng không xác định quyền truy cập của người dùng. Đây là một lỗ hổng bảo mật vì dữ liệu nội bộ có thể bị truy cập trái phép.

Nguyên nhân gốc rễ của vấn đề là ứng dụng chưa tích hợp Spring Security. Khi chưa có Spring Security, ứng dụng không tạo Security Filter Chain để chặn và kiểm tra các request trước khi chúng được xử lý bởi Controller. Do đó toàn bộ endpoint đều ở trạng thái công khai (public).

Để khắc phục vấn đề này, cần bổ sung Spring Security vào dự án và cấu hình sao cho chỉ những người dùng đã xác thực mới được phép truy cập các endpoint bảo vệ. Riêng trang chủ `/` có thể được cho phép truy cập công khai, còn các endpoint khác như `/products` phải yêu cầu đăng nhập trước khi truy cập.