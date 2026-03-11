import java.util.*;

public class Problem9TransactionTwoSum {

    public static void twoSum(int[] arr,int target){

        HashMap<Integer,Integer> map=new HashMap<>();

        for(int num:arr){

            int comp=target-num;

            if(map.containsKey(comp)){
                System.out.println(num+" + "+comp+" = "+target);
            }

            map.put(num,1);
        }
    }

    public static void main(String[] args) {

        int[] arr={500,300,200};

        twoSum(arr,500);
    }
}