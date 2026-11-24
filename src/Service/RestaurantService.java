package Service;

import dto.Food;
import dto.Order;
import dto.OrderType;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class RestaurantService {
   private ArrayList<Food> foodList  =new ArrayList<>() ;
   private ArrayList<Order> orderList = new ArrayList<>();
   private int nextOrderNo=0;

   //메뉴 목록 읽고 파일이 없거나 읽지 못하면 빈 목록으로 시작-> 결과 메세지 반환
   public String loadFood(){

   }

   //메뉴 목록 전체를 파일에 저장
   public boolean saveFood(){

   }

   //메뉴 등록
   public int adddFood(Food food){
       int foodNo =1;
       if (!foodList.isEmpty()){
           Food lastFood= foodList.get(foodList.size()-1);
           foodNo = lastFood.getFoodNo()+1;
       }
       food.setFoodNo(foodNo);
       foodList.add(food);
       return foodNo;
   }//adddFood

    //전체 메뉴 목록을 반환한다.
   public ArrayList<Food> getAllFoods(){
       return foodList;

   }
   //메뉴 번호로 메뉴를 찾는다. 없으면 null값
    public Food findFood(int foodNo){
       for (Food food:foodList){
           if (food.getFoodNo() == foodNo){
               return food;
           }
       }
       return null;

    }
    //주문 번호 부여 등록 반환
    public int addorder(Order order){
       nextOrderNo++;
       order.setOrderNo(nextOrderNo);
       orderList.add(order);
       return nextOrderNo;


    }

    //전체 주문 목록을 반환
    public ArrayList<Order> getAllOder(Order order){
       return orderList;

    }
    //해당 구분 주문의 합계 금액을 반환
    public  int getSalesTotal(OrderType type){
       int total=0;
       for (Order order:orderList){
           if (order.getType()==type){
               total+=order.getTotalPrice();
           }
       }
       return total;

    }

    //전체 주문의 합계 금액을 반환한다.
    public int getTotalSales(){
       int storeSales = getSalesTotal(OrderType.STORE);
       int deliverySales = getSalesTotal(OrderType.DELIVERY);

       return storeSales+deliverySales;

    }

    //오늘 날짜 형식 반환
    public String getToday(){
        LocalDate today =LocalDate.now();
        DateTimeFormatter formatter =DateTimeFormatter.ofPattern("yyyy년MM월dd일");

        return today.format(formatter);

    }
    //매출보고서 텍스트 파일 출력
    public String writeReport(){

    }

}
