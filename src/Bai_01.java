package Sesion01.Bai_01;

/*
public class Main {
Mã lỗi:
    public RechargeService() {
        // Lỗi: Tự khởi tạo dependency (hard-code)
        this.gateway = new InternalPaymentGateway();
    }
    public void processRecharge(String username, double amount){
        gateway.pay(amount);
        System.out.println("Nạp: "+ amount + " cho "+ username);
    }
    Vi phạm Ioc: Thay vì nhường quyền khởi tạo đối tượng cho hệ thống và được chờ tiên vào class RechargeService lại tự dùng từ khóa new để tạo đối tượng
    Gắn chết phụ thuộc: Việc dùng new khiến RechargeService bị trói chặt duy nhất vào InternalPaymentGateway
    Hậu quả: Khi muốn thêm các ngân hàng khác phải bắt buộc mở mã nguồn của RechargeService ra để sửa thành new MomoGateway(). Việc dụng chạ vào code cũ đang chạy ổn định dễ phát sinh lỗi

    Giải pháp chuẩn: Bỏ khởi tạo new, truyền giao diện vào Constructir để nhận Dependency bên ngoài:
    public RechargeService(PaymentGateway gateway) {
    this.gateway = gateway; // Hệ thống tự tiêm Momo, ZaloPay hoặc Internal vào đây
}
}*/