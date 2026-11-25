package Service;

import dto.Food;

public class TestMenu {
    public static void addTestFoods(RestaurantService service) {
        service.adddFood(new Food("립아이 스테이크", 40800));
        service.adddFood(new Food("갈릭 스테이크", 39900));
        service.adddFood(new Food("텐더롤 스테이크", 38800));
        service.adddFood(new Food("립아이 스테이크 & 랍스타", 52800));
        service.adddFood(new Food("씨푸드 갈릭 파스타", 23300));
        service.adddFood(new Food("스파이시 오일 파스타", 19800));
        service.adddFood(new Food("갈릭 까르보나라", 20800));
        service.adddFood(new Food("까망베르 케일 샐러드", 18300));
        service.adddFood(new Food("카프레제 바질 샐러드", 16800));
        service.adddFood(new Food("레모네이드", 5900));
        service.adddFood(new Food("레드베리 와인 쿨러", 6900));
        service.adddFood(new Food("콜라", 5800));
    }
}

