import java.util.Scanner;

public class EVCplus1 {


    static double balance = 100.0;
    static int correctPin = 1234;


    static String[] transactionHistory = new String[10];
    static int historyCount = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("====== SYSTEM LOGIN ======");

        if (!login(scanner)) {
            System.out.println("PIN-kaaga waa khaldan yahay. Barnaamijku waa xirmay!");
            return; // Haddii PIN-ku khaldmo, barnaamijka ayaa istaagaya
        }

        int option;
        // 3. Do-While Loop si menu-gu u noqdo mid soo noqnoqda
        do {
            System.out.println("\n===== EVC PLUS =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Send Money");
            System.out.println("3. Buy Airtime");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Choose Option: ");
            option = scanner.nextInt();

            // Switch Statement loo isticmaalay doorashada menu-ga
            switch (option) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    sendMoney(scanner);
                    break;
                case 3:
                    buyAirtime(scanner);
                    break;
                case 4:
                    showHistory();
                    break;
                case 5:
                    System.out.println("Waad ku mahadsan tahay isticmaalka EVC Plus. Macasalaama!");
                    break;
                default:
                    System.out.println("Doorasho khaldan! Fadlan isku day markale.");
            }
        } while (option != 5);

        scanner.close();
    }

    // ================= METHOD DESCRIPTIONS =================

    // 1. login() - Xaqiijinta PIN-ka
    public static boolean login(Scanner scanner) {
        System.out.print("Fadlan geli PIN-kaaga EVC Plus: ");
        int enteredPin = scanner.nextInt();
        return enteredPin == correctPin;
    }

    // 2. checkBalance() - Soo bandhigista Balance-ka
    public static void checkBalance() {
        System.out.println("\n[- Check Balance -]");
        System.out.printf("Haragaaga waa: $%.2f\n", balance);
    }

    // 3. sendMoney() - Lacag u dirista aqoonsi kale
    public static void sendMoney(Scanner scanner) {
        System.out.println("\n[- Send Money -]");
        System.out.print("Geli lambarka aad u direysid (e.g., 61xxxxxxx): ");
        String phone = scanner.next();
        System.out.print("Geli lacagta aad direysid ($): ");
        double amount = scanner.nextDouble();

        // If-Else Statement si loo hubiyo haddii lacagtu kugu filan tahay
        if (amount <= 0) {
            System.out.println("Lacagta aad u direysid waa inay ka weynaataa $0.");
        } else if (amount <= balance) {
            balance -= amount; // balance = balance - amount;
            String record = "Waxaad $" + amount + " u dirtay lambarka: " + phone;
            System.out.println("Mahadsanid, " + record);

            // Ku kaydi taariikhda dhexdeeda (Array)
            addTransaction(record);
        } else {
            System.out.println("Haragaagu kuguma filna si aad u dirtid $" + amount);
        }
    }

    // 4. buyAirtime() - Ku shubashada ku dhex jirta
    public static void buyAirtime(Scanner scanner) {
        System.out.println("\n[- Buy Airtime -]");
        System.out.print("Geli lacagta Airtime-ka aad rabto ($): ");
        double airtimeAmount = scanner.nextDouble();

        if (airtimeAmount <= 0) {
            System.out.println("Lacagta airtime-ka waa inay ka weynaataa $0.");
        } else if (airtimeAmount <= balance) {
            balance -= airtimeAmount;
            String record = "Waxaad ku shubatay Airtime ah: $" + airtimeAmount;
            System.out.println("Mahadsanid, " + record);

            // Ku kaydi taariikhda dhexdeeda (Array)
            addTransaction(record);
        } else {
            System.out.println("Haragaagu kuguma filna.");
        }
    }

    // 5. showHistory() - Soo bandhigista taariikhda la isticmaalay For Loop
    public static void showHistory() {
        System.out.println("\n[- Transaction History -]");
        if (historyCount == 0) {
            System.out.println("Wax transaction ah weli maadan samayn.");
            return;
        }

        // For Loop si loo akhriyo xogta array-ga ku jirta
        for (int i = 0; i < historyCount; i++) {
            System.out.println((i + 1) + ". " + transactionHistory[i]);
        }
    }

    // Method caawinaad ah si xogta loogu daro Array-ga
    public static void addTransaction(String detailedRecord) {
        if (historyCount < transactionHistory.length) {
            transactionHistory[historyCount] = detailedRecord;
            historyCount++;
        } else {
            // Haddii array-gu buuxsamo (ka weynaado 10), waxaan dib u habaynaynaa booska
            for (int i = 1; i < transactionHistory.length; i++) {
                transactionHistory[i - 1] = transactionHistory[i];
            }
            transactionHistory[transactionHistory.length - 1] = detailedRecord;
        }
    }
}
