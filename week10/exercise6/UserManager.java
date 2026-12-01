public class UserManager {
    private User activeUser = null;

    public User getActiveUser() {
        return activeUser;
    }

    // the new user becomes the only active user and gets one month of membership
    public void createUser(String name) {
        activeUser = new User(name, 1);
    }

    public void extendMembership(int months) {
        activeUser.addMonths(months);
    }
}
