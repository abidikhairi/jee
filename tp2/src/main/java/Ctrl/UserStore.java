package Ctrl;

import java.util.List;

public class UserStore {

    private List<User> users;

    public UserStore() {
        this.users = List.of(
          new User("admin.fsjegj@gmail.com","jee2026"),
          new User("test@gmail.com","test2026"),
          new User("bis@gmail.com","bis2026")
        );
    }

    public boolean find(String email, String password) {
        boolean exists = false;
        for (int i = 0; i < this.users.size(); i++) {
            User u = this.users.get(i);
            if (u.getEmail().equals(email) && u.getPassword().equals(password)) {
                exists = true;
            }
        }

        return exists;
    }

    public void add(String e, String p) {
        User u = new User(e, p);
        if (!this.find(e, p)) {
            this.users.add(u);
        }
    }

}
