import java.util.*;

class Bucket{

    int tokens;
    long last;

    Bucket(int limit){
        tokens=limit;
        last=System.currentTimeMillis();
    }
}

public class Problem6RateLimiter {

    HashMap<String,Bucket> map=new HashMap<>();

    int LIMIT=1000;

    public boolean check(String client){

        map.putIfAbsent(client,new Bucket(LIMIT));

        Bucket b=map.get(client);

        if(b.tokens>0){
            b.tokens--;
            return true;
        }

        return false;
    }

    public static void main(String[] args) {

        Problem6RateLimiter r=new Problem6RateLimiter();

        System.out.println(r.check("client1"));
        System.out.println(r.check("client1"));
    }
}