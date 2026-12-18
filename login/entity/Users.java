package oops.login.entity;

import oops.login.enums.Role;

public class Users {
    private long id;
    private String username;
    private String password;
    private Role role;
    private boolean is_active;

    public Users(long id,String username,String password,Role role,boolean is_active){
        this.id = id;
        this.username = username;
        this.password = password;
        this.role = role;
        this.is_active = is_active;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public boolean isIs_active() {
        return is_active;
    }

    public void setIs_active(boolean is_active) {
        this.is_active = is_active;
    }
}
