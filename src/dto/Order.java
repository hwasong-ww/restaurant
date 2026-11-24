package dto;

import java.util.Map;

public abstract class Order {
    int orderNo;
    OrderType type;
    Map<Food, Integer> orderedFoods;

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
        return "주문 번호(" +orderNo+
            ")" + "[" + type + "]"+
                     orderedFoods +
                '}';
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