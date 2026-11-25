package dto;

import java.util.Map;
import java.util.StringJoiner;

public abstract class Order {
    private int orderNo;
    private OrderType type;
    private Map<Food, Integer> orderedFoods;

    public Order() {

    }

    public Order(OrderType type, Map<Food, Integer> orderedFoods) {
        this.type = type;
        this.orderedFoods = orderedFoods;
    }

    public int getTotalPrice(){
        int totalprice=0;
        for(Map.Entry<Food,Integer>entry:orderedFoods.entrySet()){
            Food food=entry.getKey();
            int quantity =entry.getValue();

            totalprice= totalprice+ food.getPrice()*quantity;
        }
        return totalprice;

    }

    @Override
    public String toString() {
        StringJoiner foods = new StringJoiner(" / ");

        for (Map.Entry<Food, Integer> entry : orderedFoods.entrySet()) {
            Food food = entry.getKey();
            foods.add(food.getFoodName() + " " + food.getPrice() + "원 "
                    + entry.getValue() + "개");
        }

        return "주문번호(" + orderNo + "번) [" + type.getLabel() + "] "
                + foods + " (합계 " + getTotalPrice() + "원)";
    }


    public int getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(int orderNo) {
        this.orderNo = orderNo;
    }

    public OrderType getType() {
        return type;
    }

    public void setType(OrderType type) {
        this.type = type;
    }

    public Map<Food, Integer> getOrderedFoods() {
        return orderedFoods;
    }

    public void setOrderedFoods(Map<Food, Integer> orderedFoods) {
        this.orderedFoods = orderedFoods;
    }
}