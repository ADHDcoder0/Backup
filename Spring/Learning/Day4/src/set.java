import java.util.HashSet;
import java.util.Set;

public class set {
    public static void main(String[] args) {
        Set<String> roles = new HashSet<String>();
        roles.add("admin");
        roles.add("user");
        roles.add("user");

        for (String role :roles){
            System.out.println(role);
          //  roles.get(0); Not Allowed
        }
    }
}
