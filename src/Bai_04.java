package Sesion01.Bai_04;

import java.lang.reflect.Constructor;

/*
public class Main {
    1. So sánh nhanh 2 giải pháp DI
    Constructor Injection (Tối ưu): Hỗ trợ từ khóa final (đảm bảo tính bất biến), phát hiện lỗi thiếu Bean ngay lúc khởi động app, rất dễ viết Unit Test (có thể tự tiêm Mock object trực tiếp).
    Field Injection (@Autowired trên biến): Code ngắn gọn nhưng dễ dính NullPointerException, cực kỳ khó Unit Test vì bị phụ thuộc chặt vào framework.

    2. Giải quyết bẫy "Đứt mạng SMS"
    Kiến trúc xử lý: Áp dụng cơ chế Fallback (Thoái lui) bằng try-catch. Thử gửi SMS, nếu rớt mạng (catch) -> tự động chuyển sang gửi Email.
    Liên hệ với DI: Việc dùng Constructor Injection cho phép bạn dễ dàng truyền một MockSmsSender (cố tình cấu hình báo lỗi mạng) vào để test kịch bản Fallback này mà không cần chạy toàn bộ Spring Boot.
    3. Chốt quyết định
    Chọn Constructor Injection. Đây là chuẩn mực (Best Practice) giúp hệ thống an toàn tuyệt đối, dễ bảo trì và dễ dàng cô lập để test các rủi ro hệ thống bên ngoài.
}
*/