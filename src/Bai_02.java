package Sesion01.Bai_02;

/*public class Main {
//Mã lỗi:
    @Component
    public class PlaySession(){
        private double playtime = 0;
        public void addTime(double time){
            this.playtime += time;
        }
    }
//Mã sửa:
    @Component
    @Scope("prototype") // Yêu cầu Spring tạo mới instance mỗi lần gọi
    public class PlaySession {
        private double playTime = 0;
        public void addTime(double time){
            this.playtime += time;
        }
    }

    Lý do:
        Nguyên nhân: Khi khai báo Component mà không cấu hình thêm gì Spring IoC Container sẽ mặc định khởi tạo Bean này dưới dạng Singleton Scope.

        giải thích tính nhầm tiền:
        Khi Máy 01 gọi hàm addTime(), nó làm thay đổi giá trị biến playTime chung.
        Do Máy 02 cũng đang trỏ (reference) tới cùng một đối tượng PlaySession đó, nên khi Máy 02 hiển thị hoặc trừ tiền, nó lấy luôn giá trị playTime mà Máy 01 vừa sửa.
        Hệ quả: Mọi máy trạm trong quán đang "chơi chung trên một tài khoản". Đây là một lỗi nghiêm trọng khi dùng Singleton cho các class có chứa trạng thái (stateful).
}*/