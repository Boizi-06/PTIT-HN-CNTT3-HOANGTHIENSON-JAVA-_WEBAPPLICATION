package Bai_05.example;

import SESSION01.SESSION01_05.config.AppConfig;
import SESSION01.SESSION01_05.model.SystemConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        // Bước 1: Khởi tạo IoC Container thông qua lớp cấu hình AppConfig thay vì XML
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // Bước 2: Yêu cầu Spring Container trả về Bean SystemConfig
        SystemConfig config = context.getBean(SystemConfig.class);

        // Bước 3: In kết quả ra màn hình để kiểm chứng @Value đã hoạt động
        config.printConfigInfo();
    }
}