import java.util.*;

public class Problem2FlashSaleInventory {

    HashMap<String,Integer> stock = new HashMap<>();
    Queue<Integer> waitingList = new LinkedList<>();

    public void addProduct(String product,int quantity){
        stock.put(product,quantity);
    }

    public synchronized void purchase(String product,int userId){

        int qty = stock.getOrDefault(product,0);

        if(qty>0){
            stock.put(product,qty-1);
            System.out.println("Purchase success. Remaining: "+(qty-1));
        }
        else{
            waitingList.add(userId);
            System.out.println("Added to waiting list");
        }
    }

    public static void main(String[] args) {

        Problem2FlashSaleInventory obj = new Problem2FlashSaleInventory();

        obj.addProduct("IPHONE15",100);

        obj.purchase("IPHONE15",1);
        obj.purchase("IPHONE15",2);
    }
}