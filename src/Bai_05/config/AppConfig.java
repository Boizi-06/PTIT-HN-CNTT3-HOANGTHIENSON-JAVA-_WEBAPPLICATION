package Bai_05.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "org")
public class AppConfig {
    // Class này đóng vai trò như bộ não thay thế file XML.
    // @ComponentScan sẽ tự động rà soát toàn bộ thư mục "org.example" và các thư mục con
    // để tìm kiếm và khởi tạo các class có gắn @Component.
}