import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Beverage> orders = new ArrayList<>();
        int nextOrderNum = 1;

        while (true) {
            System.out.println("\n안녕하세요, jianna 카페입니다. 무엇을 원하시나요?");
            System.out.println("1. 주문하기  2. 매출 보기  3. 종료");
            System.out.print("선택: ");
            while (!scanner.hasNextInt()) {
                scanner.next();
                System.out.println("숫자를 입력해주세요.");
            }
            int menu = scanner.nextInt();
            scanner.nextLine();

            switch (menu) {
                case 1 -> {
                    Beverage order = createOrder(scanner, nextOrderNum);
                    if (order != null) {
                        orders.add(order);
                        nextOrderNum++;
                        System.out.println("주문이 완료되었습니다! " + order.calculatePrice() + "원을 지불해주세요.");
                    }
                }
                case 2 -> printOrders(orders);
                case 3 -> {
                    System.out.println("주문을 종료합니다.");
                    scanner.close();
                    return;
                }
                default -> System.out.println("잘못된 선택입니다. 메뉴를 다시 골라주세요!");
            }
        }
    }

    private static Beverage createOrder(Scanner scanner, int orderNum) {
        System.out.println("\n[메뉴판]");
        System.out.println("1. 아메리카노  2. 라떼  3. 바닐라라떼  4. 헤이즐넛라떼");
        System.out.println("5. 그린티  6. 블랙티  7. 허브티  8. 말차라떼  9. 밀크티");

        int choice;
        while (true) {
            System.out.print("메뉴 선택: ");
            while (!scanner.hasNextInt()) {
                scanner.next();
                System.out.println("숫자를 입력해주세요.");
            }
            choice = scanner.nextInt();
            scanner.nextLine();
            if (choice >= 1 && choice <= 9) {
                break;
            }
            System.out.println("잘못된 선택입니다. 번호를 다시 골라주세요!");
        }

        String temperature;
        while (true) {
            System.out.println("온도를 선택해주세요.");
            System.out.print("(1. HOT  2. ICE): ");
            while (!scanner.hasNextInt()) {
                scanner.next();
                System.out.println("숫자를 입력해주세요.");
            }
            int temp = scanner.nextInt();
            scanner.nextLine();
            if (temp == 1) {
                temperature = "HOT";
                break;
            }
            if (temp == 2) {
                temperature = "ICE";
                break;
            }
            System.out.println("알맞은 숫자를 입력해주세요.");
        }

        return switch (choice) {
            case 1 -> createCoffee(scanner, orderNum, temperature, "아메리카노", "NONE", "NONE");
            case 2 -> createCoffee(scanner, orderNum, temperature, "라떼", "NORMAL", "NONE");
            case 3 -> createCoffee(scanner, orderNum, temperature, "바닐라라떼", "NORMAL", "VANILLA");
            case 4 -> createCoffee(scanner, orderNum, temperature, "헤이즐넛라떼", "NORMAL", "HAZELNUT");
            case 5 -> createTea(scanner, orderNum, temperature, "그린티", "NONE", "GREEN");
            case 6 -> createTea(scanner, orderNum, temperature, "블랙티", "NONE", "BLACK");
            case 7 -> createTea(scanner, orderNum, temperature, "허브티", "NONE", "HERB");
            case 8 -> createTea(scanner, orderNum, temperature, "말차라떼", "NORMAL", "GREEN");
            case 9 -> createTea(scanner, orderNum, temperature, "밀크티", "NORMAL", "BLACK");
            default -> null;
        };
    }

    private static Coffee createCoffee(Scanner scanner, int orderNum, String temperature,
                                       String name, String milkType, String taste) {
        String milk = "NONE".equals(milkType) ? "NONE" : pickMilk(scanner);

        int shots;
        while (true) {
            System.out.print("샷을 추가하시겠습니까? (추가하지 않는다면 0을 써주세요.): ");
            while (!scanner.hasNextInt()) {
                scanner.next();
                System.out.println("숫자를 입력해주세요.");
            }
            shots = scanner.nextInt();
            scanner.nextLine();
            if (shots >= 0) {
                break;
            }
            System.out.println("올바른 숫자를 입력해주세요.");
        }

        boolean isDecaf;
        while (true) {
            System.out.println("디카페인으로 하시겠습니까?");
            System.out.print("(1. 예  2. 아니오): ");
            while (!scanner.hasNextInt()) {
                scanner.next();
                System.out.println("숫자를 입력해주세요.");
            }
            int decaf = scanner.nextInt();
            scanner.nextLine();
            if (decaf == 1) {
                isDecaf = true;
                break;
            }
            if (decaf == 2) {
                isDecaf = false;
                break;
            }
            System.out.println("알맞은 숫자를 입력해주세요.");
        }

        return new Coffee(orderNum, name, 1000, temperature, shots, isDecaf, milk, taste);
    }

    private static Tea createTea(Scanner scanner, int orderNum, String temperature,
                                 String name, String milkType, String taste) {
        String milk = "NONE".equals(milkType) ? "NONE" : pickMilk(scanner);
        return new Tea(orderNum, name, 1500, temperature, milk, taste);
    }

    private static String pickMilk(Scanner scanner) {
        while (true) {
            System.out.println("우유를 선택해주세요.");
            System.out.print("(1. NORMAL  2. OAT): ");
            while (!scanner.hasNextInt()) {
                scanner.next();
                System.out.println("숫자를 입력해주세요.");
            }
            int milk = scanner.nextInt();
            scanner.nextLine();
            if (milk == 1) {
                return "NORMAL";
            }
            if (milk == 2) {
                return "OAT";
            }
            System.out.println("올바른 숫자를 입력해주세요.");
        }
    }

    private static void printOrders(List<Beverage> orders) {
        if (orders.isEmpty()) {
            System.out.println("주문 내역이 없습니다.");
            return;
        }
        int totalPrice = 0;
        for (Beverage order : orders) {
            order.orderLog();
            totalPrice += order.calculatePrice();
        }
        System.out.println("총 금액: " + totalPrice + "원");
    }
}