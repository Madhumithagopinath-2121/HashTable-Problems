import java.util.*;

public class Problem5RealTimeAnalytics {

    HashMap<String,Integer> pageViews=new HashMap<>();
    HashMap<String,Set<String>> uniqueVisitors=new HashMap<>();
    HashMap<String,Integer> sources=new HashMap<>();

    public void process(String url,String user,String source){

        pageViews.put(url,pageViews.getOrDefault(url,0)+1);

        uniqueVisitors.putIfAbsent(url,new HashSet<>());
        uniqueVisitors.get(url).add(user);

        sources.put(source,sources.getOrDefault(source,0)+1);
    }

    public static void main(String[] args) {

        Problem5RealTimeAnalytics a=new Problem5RealTimeAnalytics();

        a.process("/news","user1","google");
        a.process("/news","user2","facebook");

        System.out.println(a.pageViews);
        System.out.println(a.sources);
    }
}
