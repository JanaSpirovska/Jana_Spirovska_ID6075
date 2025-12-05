import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
      String bank ="";
      int amount = 0;
      Account myAccount;

      InputStreamReader inputStreamReader = new InputStreamReader(System.in);
      BufferedReader bufferedReader = new BufferedReader(inputStreamReader);

      try {
          System.out.println("Enter bank name: ");
          bank = bufferedReader.readLine();
          System.out.println("Enter initial amount on the account: ");
          amount = Integer.parseInt(bufferedReader.readLine());

          myAccount = new Account(bank, amount);
          int option = 0;
          while (myAccount.getAmount() > 0) {
              System.out.println("Choose some option: ");
              System.out.println("1 - Bank Overview");
              System.out.println("2 - Amount Overview");
              System.out.println("3 - Add Cash");
              System.out.println("4 - Withdraw Cash");
              System.out.println("5 - Clear Account");

              option = Integer.parseInt(bufferedReader.readLine());

              switch (option) {
                  case 1:
                      System.out.println("Bank name: " + myAccount.getBank());
                      break;
                  case 2:
                      System.out.println("Current amount: " + myAccount.getAmount());
                      break;
                  case 3:
                      System.out.println("Enter the amount you want to add: ");
                      int plus = Integer.parseInt(bufferedReader.readLine());
                      myAccount.add(plus);
                      break;
                  case 4:
                      System.out.println("Enter the amount you want to withdraw: ");
                      int minus = Integer.parseInt(bufferedReader.readLine());
                      myAccount.withdraw(minus);
                      break;
                  case 5:
                      System.out.println("Clearing whole amount from the account...");
                      myAccount.withdraw(myAccount.getAmount());
                      break;
                  default:
                      System.out.println("Invalid option");
                      break;
              }
          }
      } catch(IOException exception) {
          exception.printStackTrace();
      } catch(NumberFormatException e) {
          System.out.println("Invalid input...");
      } catch(InsufficientException e) {
          System.out.println(e.getMessage());
      }


    }
}