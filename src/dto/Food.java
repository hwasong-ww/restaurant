package dto;

public class Food extends Order{
    int foodNo;
    String foodName;
    int price;

    public Food(String foodName,int price){
        this.foodName=foodName;
        this.price=price;
    }

    @Override
    public String toString() {
        return  foodNo + "." + foodName + ", " + price ;
    }

    public int getFoodNo() {
        return foodNo;
    }

    public void setFoodNo(int foodNo) {
        this.foodNo = foodNo;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}
