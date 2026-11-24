package dto;

import java.util.Map;

public class DeliveryOrder extends Order{
    private String buyerPhone;
    private String buyerAddress;

    public DeliveryOrder(){


    }
    public DeliveryOrder(String buyerPhone, String buyerAddress, Map<Food,Integer> orderedFoods){
        super(OrderType.DELIVERY,orderedFoods); // Order에 주문 종류와 음식 목록 전달
        this.buyerPhone=buyerPhone;// DeliveryOrder에 전화 번호 저장
        this.buyerAddress=buyerAddress;// DeliveryOrder에 주소 저장

    }

    @Override
    public String toString() {
        return super.toString()+
                ", 전화번호:" + buyerPhone +
                ", 주소:" + buyerAddress;
    }

    public String getBuyerPhone() {
        return buyerPhone;
    }

    public void setBuyerPhone(String buyerPhone) {
        this.buyerPhone = buyerPhone;
    }

    public String getBuyerAddress() {
        return buyerAddress;
    }

    public void setBuyerAddress(String buyerAddress) {
        this.buyerAddress = buyerAddress;
    }
}
