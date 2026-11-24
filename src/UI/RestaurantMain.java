package UI;

import Service.RestaurantService;
import dto.DeliveryOrder;
import dto.Food;
import dto.OrderType;

import java.util.ArrayList;
import java.util.Scanner;

public class RestaurantMain {
    private Scanner sc = new Scanner(System.in);
    private RestaurantService service = new RestaurantService();


    public static void main(String[] args) {
        RestaurantMain app = new RestaurantMain();
        app.run();

    }
    public void run(){
        System.out.println();
        while (true){
            printMenu();
            System.out.println("메뉴 선택 > ");
            int menu =readInt();

            switch (menu){
                case 1:

                case 2:
                case 3:
                case 4:
                case 5:
                case 0:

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
        String foodname= sc.nextLine().;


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
            newOrder = new DeliveryOrder(phone,address,or)
        }


    }

    //메뉴 번호와 수량을 반복 입력 받아 Map에 담는다
    private void inputFoods(){}



}
