import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập vào tên khách hàng: ");
        String cusName = sc.nextLine();

        System.out.println("Nhập vào tên sản phẩm: ");
        String namePro = sc.nextLine();

        System.out.println("Nhập vào số lượng sản phẩm: ");
        int quantity = Integer.parseInt(sc.nextLine());

        System.out.println("Nhập vào giá sản phẩm: ");
        float price = Float.parseFloat(sc.nextLine());

        System.out.println("Khách có thẻ thành viên ? (true/false): ");
        boolean isCardMemberShip = Boolean.parseBoolean(sc.nextLine());

        float totalAmount = quantity * price;
        double memberDiscount = 0;
        if (isCardMemberShip) {
            memberDiscount = totalAmount * 0.1f;
        }
        double amountAfterDiscount = totalAmount - memberDiscount;
        double vat = totalAmount * 0.08;
        double totalPayment = amountAfterDiscount + vat;

        System.out.println("============ HÓA ĐƠN ============");
        System.out.printf("Khách hàng: %s%n", cusName);
        System.out.printf("Sản phẩm: %s%n", namePro);
        System.out.printf("Số lượng: %d%n", quantity);
        System.out.printf("Đơn giá: %.2f%n", price);
        System.out.printf("Thành tiền: %.2f%n", totalAmount);
        System.out.printf("Giảm giá thành viên: %.2f%n", memberDiscount);
        System.out.printf("VAT (8%%): %.2f%n", vat);
        System.out.printf("Tổng tiền thanh toán: %.2f%n", totalPayment);
    }
}