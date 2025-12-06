import java.util.HashMap;
import java.util.Map;

public class Maps {
    public static void main(String[] args) {
        Map<Integer,String> userMap = new HashMap<>();//Using Wraapper Integre insed of int
        //No Duplicate key
        //No multipple connections
        userMap.put(1,"A");
        userMap.put(2,"B");
        userMap.put(3,"C");
        userMap.put(4,"D");

        for(int n : userMap.keySet()){
            System.out.println(userMap.get(n));
        }
        for(Map.Entry<Integer,String> entry : userMap.entrySet()){
            System.out.println(entry.getValue());
        }
    }
}
