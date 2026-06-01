import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    BankAccount bankAccount = new BankAccount();

        System.out.println("========= CHUONG TRINH ATM ========");
        System.out.println("Số dư hiện tại: " + bankAccount.getBalance());
        System.out.println("Số dư tối thiểu cần duy trì: 50000.0 VND");

        while(true){
            System.out.println("Nhập số tiền muốn rút (hoặc nhập 0 để thoát): ");
            try{
                double withdrawAmount = Double.parseDouble(scanner.nextLine());
                if(withdrawAmount == 0){
                    System.out.println("Cảm ơn bạn đã sử dụng dịch vụ. Hẹn gặp lại!");
                    break;
                }

                bankAccount.withdraw(withdrawAmount);
                System.out.println("Giao dịch thành công!");
                System.out.println("=> Số tiền đã rút: " + withdrawAmount + " VNĐ");
                System.out.println("=> Số dư còn lại: " + bankAccount.getBalance() + " VNĐ");

            }catch(NumberFormatException e){
                System.err.println("Lỗi: Vui lòng nhập một số ");
            }catch(InsufficientBalanceException | MinimumBalanceException | IllegalArgumentException e){
                System.err.println("Lỗi: " + e.getMessage());
            }
        }
        scanner.close();
    }
}