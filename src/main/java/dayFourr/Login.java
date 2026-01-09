package dayFourr;

import java.util.Objects;

public class Login {
    String username ;
    String password ;
    public Login(String username,String password){
        if (Objects.equals(password, "Route1234")){
            System.out.println("hello "+username+" welcome back ");
        }
        else {
            System.out.println("password is incorrect access denied ");
        }
    }
}
