package Service;

import dto.Food;
import dto.Order;
import dto.OrderType;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

public class RestaurantService {
    private static final String FILE_NAME = "food.dat";
   private ArrayList<Food> foodList  =new ArrayList<>() ;
   private ArrayList<Order> orderList = new ArrayList<>();
   private int nextOrderNo=0;

   //메뉴 목록 읽고 파일이 없거나 읽지 못하면 빈 목록으로 시작-> 결과 메세지 반환
   public String loadFood(){
       try (ObjectInputStream input =
                    new ObjectInputStream(Files.newInputStream(Path.of(FILE_NAME)))) {

           Object saved = input.readObject();

           if (!(saved instanceof ArrayList<?> savedList)) {
               throw new IOException("메뉴 목록 형식이 올바르지 않습니다.");
           }

           ArrayList<Food> loadedFoods = new ArrayList<>();

           for (Object item : savedList) {
               if (!(item instanceof Food food)) {
                   throw new IOException("메뉴 데이터 형식이 올바르지 않습니다.");
               }
               loadedFoods.add(food);
           }

           foodList = loadedFoods;
           return "food.dat에서 메뉴 " + foodList.size() + "건을 불러왔습니다.";

       } catch (NoSuchFileException e) {
           foodList.clear();
           return "food.dat 파일이 없어 빈 메뉴 목록으로 시작합니다.";
       } catch (IOException | ClassNotFoundException e) {
           foodList.clear();
           return "food.dat 파일을 읽지 못해 빈 메뉴 목록으로 시작합니다.";
       }

   }

   //메뉴 목록 전체를 파일에 저장-> 꺼도 사라지지 않게
   public boolean saveFood(){
       try (ObjectOutputStream output =
                    new ObjectOutputStream(Files.newOutputStream(Path.of(FILE_NAME)))) {
           output.writeObject(foodList);
       } catch (IOException e) {
           return false;
       }

       return true;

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
    public ArrayList<Order> getAllOder(){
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
        String today = getToday();
        String fileName = "Report_" + today + ".txt";

        try (BufferedWriter writer = Files.newBufferedWriter(Path.of(fileName))) {
            writer.write("[ Restaurant 매출 보고서 ]");
            writer.newLine();
            writer.write(today);
            writer.newLine();
            writer.newLine();

            writer.write("--- 주문 내역 (" + orderList.size() + "건) ---");
            writer.newLine();

            for (Order order : orderList) {
                writer.write(order.toString());
                writer.newLine();
            }

            writer.newLine();
            writer.write("[ 매장 판매 합계 ] " + getSalesTotal(OrderType.STORE) + "원");
            writer.newLine();
            writer.write("[ 배달 판매 합계 ] " + getSalesTotal(OrderType.DELIVERY) + "원");
            writer.newLine();
            writer.write("[ 총 매출 합계   ] " + getTotalSales() + "원");
            writer.newLine();
        } catch (IOException e) {
            return null;
        }

        return fileName;

    }

}
