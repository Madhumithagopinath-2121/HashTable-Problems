import java.util.*;

public class Problem7AutocompleteSystem {

    HashMap<String,Integer> queries=new HashMap<>();

    public void add(String q){
        queries.put(q,queries.getOrDefault(q,0)+1);
    }

    public List<String> search(String prefix){

        List<String> result=new ArrayList<>();

        for(String q:queries.keySet()){
            if(q.startsWith(prefix)){
                result.add(q);
            }
        }

        return result;
    }

    public static void main(String[] args) {

        Problem7AutocompleteSystem a=new Problem7AutocompleteSystem();

        a.add("java tutorial");
        a.add("javascript");
        a.add("java download");

        System.out.println(a.search("jav"));
    }
}
