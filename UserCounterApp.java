class User {

    private String name;

    private static int totalUsers = 0;

    
    User(String name) {
        this.name = name;
        totalUsers++; 
    }

   
    public static int getTotalUsers() {
        return totalUsers;
    }
}


public class UserCounterApp {
    public static void main(String[] args) {

        User u1 = new User("Harsh");
        User u2 = new User("Amit");
        User u3 = new User("Rahul");

        System.out.println("Total Users: " + User.getTotalUsers());
    }
}