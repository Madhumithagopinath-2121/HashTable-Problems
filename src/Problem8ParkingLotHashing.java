import java.util.*;

public class Problem8ParkingLotHashing {

    String[] spots=new String[500];

    int hash(String plate){
        return Math.abs(plate.hashCode())%spots.length;
    }

    public int park(String plate){

        int index=hash(plate);

        while(spots[index]!=null){
            index=(index+1)%spots.length;
        }

        spots[index]=plate;

        return index;
    }

    public static void main(String[] args) {

        Problem8ParkingLotHashing p=new Problem8ParkingLotHashing();

        System.out.println("Parked at: "+p.park("ABC1234"));
    }
}