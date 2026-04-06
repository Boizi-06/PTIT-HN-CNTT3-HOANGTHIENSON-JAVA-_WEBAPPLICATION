package Bai_03;

// Class giả lập Database Kho
class MockInventory implements InRepository {
    public int checkStock(String foodId) { return foodId.equals("BO HUC") ? 0 : 5; }
    public double getPrice(String foodId) { return 35000; }
    public void decreaseStock(String foodId, int q) { System.out.println("- Kho: Da tru " + q + " " + foodId); }
}

// Class giả lập Database Tài khoản
class MockAccount implements UserAccountRepository {
    private double balance = 50000; // Co 50k
    public double getBalance(String userId) { return balance; }
    public void deductBalance(String userId, double amount) {
        balance -= amount;
        System.out.println("- Tai khoan: Da tru " + amount + " VND");
    }
}

public class Main {
    public static void main(String[] args) {
        OrderFoodService service = new OrderFoodService(new MockInventory(), new MockAccount());

        System.out.println("--- TEST 1: MUA MI XAO BO ---");
        try {
            service.processOrder("user1", "MI XAO BO", 1);
        } catch (Exception e) {
            System.out.println("LOI: " + e.getMessage());
        }

        System.out.println("\n--- TEST 2: MUA BO HUC (HET HANG) ---");
        try {
            service.processOrder("user1", "BO HUC", 1);
        } catch (Exception e) {
            System.out.println("LOI: " + e.getMessage());
        }
    }
}