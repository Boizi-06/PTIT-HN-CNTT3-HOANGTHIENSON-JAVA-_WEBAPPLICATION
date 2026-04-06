package Bai_03;

public class OrderFoodService {
    private final InRepository inventoryRepo;
    private final UserAccountRepository userAccountRepo;

    public OrderFoodService(InRepository inventoryRepo, UserAccountRepository userAccountRepo) {
        this.inventoryRepo = inventoryRepo;
        this.userAccountRepo = userAccountRepo;
    }

    public void processOrder(String userId, String foodId, int quantity) {
        if (quantity <= 0) throw new RuntimeException("So luong phai > 0!");

        if (inventoryRepo.checkStock(foodId) < quantity) {
            throw new RuntimeException("Kho khong du hang!");
        }

        double totalCost = inventoryRepo.getPrice(foodId) * quantity;

        if (userAccountRepo.getBalance(userId) < totalCost) {
            throw new RuntimeException("Tai khoan khong du tien!");
        }

        userAccountRepo.deductBalance(userId, totalCost);
        inventoryRepo.decreaseStock(foodId, quantity);
        System.out.println("DAT MON THANH CONG: " + quantity + " " + foodId);
    }
}