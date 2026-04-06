package Bai_03;

public interface InRepository {
    int checkStock(String foodId);
    double getPrice(String foodId);
    void decreaseStock(String foodId, int quantity);
}