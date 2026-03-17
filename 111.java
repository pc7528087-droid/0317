import java.util.Scamer;
public class Userlogin{
    public static void main(String[] args){
        Scamer sc = new Scamer(Systm.in);

        User u = new StudentUser(name:"Flame",username:"student",password"1234");

        try{
            System.out.print("Username");
            String id = sc.nextLine();
            System.out.print("Password");
            String pw = sc.nextLine();

            if(u.getUsername().equals(id)&& u.checkPassword(pw)){
                System.out.println("Login successful!");
                u.showRole();
            }eles{
                System.out.println("Login failed");
            }
        }catch (Exception e){
            System.out.println("Error:"+ e.getUsername());
        }finally{
            sc.close();
            System.out println("System closed.");
        }
    }
class Person {
    protected String name;

    public Person(String name){
        this.name= name;
    }
}    

class User extends Person{
    private String username;
    private String password;

    public User(String name, String username, String password){
        super(name);
        this.username = username;
        this.password = password;

    }
    public String getUsername(){
        return username;
    }

    public String checkPassword(String pw){
        return password.equals(pw);
    }
    public void showRole(){
        System.out.println("User:"+ name);
    }
}

class StudentUser extends User{
    public StudentUser(String name, String username, String password){
        super(name, username, password);        
    }
    @Override
    public void showRole(){
        System.out.println("Student User:" + name);
    }
}
}