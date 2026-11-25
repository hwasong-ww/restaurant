package UI;

import Service.RestaurantService;
import Service.TestMenu;
import dto.DeliveryOrder;
import dto.Food;
import dto.Order;
import dto.StoreOrder;
import Service.RestaurantService;
import java.util.LinkedHashMap;
import java.util.Map;

import dto.OrderType;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class RestaurantMain {
    private Scanner sc = new Scanner(System.in);
    private RestaurantService service = new RestaurantService();


    public static void main(String[] args) {
        RestaurantMain app = new RestaurantMain();
        app.run();

    }
    public void run(){
        System.out.println(service.loadFood());
        while (true){
            printMenu();
            System.out.println("메뉴 선택 > ");
            int menu =readInt();

            switch (menu){
                case 1:
                    registerFood();
                    break;
                case 2:
                    showFood();
                    break;
                case 3:
                    order();
                    break;
                case 4:
                    showOrders();
                    break;
                case 5:
                    shoeSales();
                    break;
                case 0:
                    exit();
                    return;
                case 6:
                    if (service.getAllFoods().isEmpty()){
                        TestMenu.addTestFoods(service);
                        System.out.println("테스트 메뉴 12개를 등록했습니다.");
                        showFood();
                    }
                    else
                        System.out.println("실패");

                //default:
                    //System.out.println("잘못된 메뉴 번호 입니다. 다시 선택하세요.");
                    //break;

            }
        }//while end

    }
    //메인 메뉴를 출력 한다.
    private void printMenu(){
        System.out.println();
        System.out.println("\n====== Restaurant 매출 관리 ======");
        System.out.println(" 1. 메뉴 등록");
        System.out.println(" 2. 메뉴 조회");
        System.out.println(" 3. 주문");
        System.out.println(" 4. 주문전체보기");
        System.out.println(" 5. 매출현황");
        System.out.println(" 0. 정산 및 종료");
        System.out.println(" 6.테스트메뉴 입력");
        System.out.print("메뉴 선택 > ");
    }//printMenu 종료

    private int readInt(){
        while (true){
            String input = sc.nextLine();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e){
                System.out.println("숫자를 입력하세요. 다시 입력 > ");
            }
        }
    }// readInt 종료

    //case 1 메뉴 등록
    private  void registerFood(){
        System.out.println();
        System.out.println("--- 메뉴 등록 ---");
        System.out.println("메뉴명: ");
        String foodname = sc.nextLine();

        if (foodname.isEmpty()) {
            System.out.println("메뉴명을 입력해야 합니다.");
            return;
        }

        System.out.print("가격 : ");
        int price = readInt();if (price <= 0) {
            System.out.println("가격은 1원 이상이어야 합니다.");
            return;
        }

        Food food = new Food(foodname, price);
        int foodNo = service.adddFood(food);
        System.out.println("등록되었습니다. (메뉴번호: " + foodNo + ")");

    }
    //case 2메뉴 조회
    private void showFood(){
        System.out.println("--- 메뉴 목록 ---");
        printFoodList();

    }

    //메뉴 목록 출력
    private boolean printFoodList(){
        ArrayList<Food>foods = service.getAllFoods();
        if (foods.isEmpty()){
            System.out.println("등록된 메뉴가 없습니다.");
            return false;

        }
        for (Food food:foods){
            System.out.println(food);//메뉴 한 줄 씩 출력
        }
        return true;

    }
    // case 3 주문 (주문 구분 선택, 구분별 정보 입력, 주문 등록)
    private void order(){
        System.out.println("--- 주문 ---");
        if (service.getAllFoods().isEmpty()){
            System.out.println("등록된 메뉴가 없어 주문할 수 없습니다. 먼저 메뉴를 등록하세요.");
            return;
        }

        OrderType[] types =OrderType.values();
        for (int i =0; i< types.length;i++){
            System.out.println(" " + (i + 1) + ". " + types[i].getLabel() + " 주문");
        }
        System.out.println("선택> ");
        int choice = readInt();

        if (choice<1 || choice > types.length){
            System.out.println("잘못된 주문 구분입니다.");
            return;
        }
        OrderType type =types[choice-1];

        System.out.println("\n--- 주문 가능 메뉴 ---");
        printFoodList();

        Map<Food,Integer> orderedFoods = new LinkedHashMap<>(); //음식과 수량 map
        Order newOrder; //매장인지 배달인지

        if (type == OrderType.STORE){
            System.out.println("테이블 번호");
            int tableNo = readInt();

            inputFoods(orderedFoods);
            newOrder = new StoreOrder(tableNo, orderedFoods);
        }
        else {
            System.out.println("전화번호");
            String phone = sc.nextLine();

            System.out.println("주소");
            String address =sc.nextLine();

            inputFoods(orderedFoods);
            newOrder = new DeliveryOrder(phone,address,orderedFoods);

        }
        if (orderedFoods.isEmpty()){
            System.out.println("주문한 메뉴가 없어 주문이 취소되었습니다.");
            return;
        }

        service.addorder(newOrder);
        System.out.println("주문 완료");
        System.out.println(newOrder);

    }

    //메뉴 번호와 수량을 반복 입력 받아 Map에 담는다
    private void inputFoods(Map<Food,Integer> orderedFoods){
        while (true){
            System.out.println("메뉴번호 (입력이 끝나면 Enter) : ");
            String input = sc.nextLine();

            if (input.isEmpty()){
                return;
            }

            int foodNo;
            try {
                foodNo = Integer.parseInt(input);
            }catch (NumberFormatException e){
                System.out.println("숫자를 다시 입력 하세요 >");
                continue;
            }

            Food food = service.findFood(foodNo);
            if (food ==null){
                System.out.println("없는 메뉴번호입니다.");
                continue;
            }

            System.out.println("수량: ");
            int quantity = readInt();

            if (quantity<=0){
                System.out.println("수량은 1 이상이어야 합니다.");
                continue;
            }
            if (orderedFoods.containsKey(food)){
                System.out.println("이미 주문한 메뉴입니다. 수량을 "
                        + quantity + "개로 변경합니다.");
            }
            orderedFoods.put(food, quantity);

        }

    }//inputFoods end


    //4.전체 주문 보기
    private void showOrders(){
        System.out.println("\n--- 전체 주문 ---");

        ArrayList<Order> orders = service.getAllOder();
        if (orders.isEmpty()) {
            System.out.println("주문 내역이 없습니다.");
            return;
        }

        for (Order order : orders) {
            System.out.println(order);
        }

        System.out.println("총 " + orders.size() + "건");
    }

    //5. 매출현황
    private void shoeSales(){
        System.out.println("\n--- 매출 현황 ---");

        int storeSales = service.getSalesTotal(OrderType.STORE);
        int deliverySales = service.getSalesTotal(OrderType.DELIVERY);
        int totalSales = service.getTotalSales();

        System.out.println("매장 판매 합계 : " + storeSales + "원");
        System.out.println("배달 판매 합계 : " + deliverySales + "원");
        System.out.println("총 매출 합계   : " + totalSales + "원");


    }
    //0. 정산 및 종료(보고서 출력, 메뉴 저장 )
    private void exit(){
        String reportName = service.writeReport();

        if (reportName == null) {
            System.out.println("매출 보고서를 저장하지 못했습니다.");
        } else {
            System.out.println("매출 보고서를 " + reportName + " 파일로 저장했습니다.");
        }

        if (service.saveFood()) {
            System.out.println("메뉴 목록을 파일에 저장했습니다.");
        } else {
            System.out.println("메뉴 목록을 파일에 저장하지 못했습니다.");
        }

        System.out.println("프로그램을 종료합니다.");

    }




}
