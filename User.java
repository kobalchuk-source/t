package org.example.tpotest;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "Users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @NotBlank(message = "Username cannot be empty")
    private String username;
    @NotBlank(message = "password cannot be empty")
    @Size(min = 10)
    private String password;
    @Email
    @NotBlank(message = "email cannot be empty")
    private String email;

    public User(){}


    public User(String username, String password, String email){
        this.username = username;
        this.password = password;
        this.email = email;
    }

    public long getId() {
        return id;
    }
    public String getUsername(){
        return username;
    }
    public String getPassword(){
        return password;
    }
    public String getEmail(){
        return email;
    }
    public void setPassword(String password){
        this.password = password;
    }
    public void setId(Long id){
        this.id = id;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public void setUsername(String username){
        this.username = username;
    }
}
