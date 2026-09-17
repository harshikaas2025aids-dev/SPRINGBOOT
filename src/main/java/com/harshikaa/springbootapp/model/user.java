package com.harshikaa.springbootapp.model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="users")
public class user {
    @Id 
    @GeneratedValue(strategy = GenerationType.UUID)

    private String id;

    @Column(nullable = false)
    private String username;
    @Column(nullable = false)

    private String initial;
    @Column(nullable = false,unique = true)
    private String email;

    public user(String id, String username, String initial, String email) {
        this.id = id;
        this.username = username;
        this.initial = initial;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getInitial() {
        return initial;
    }

    public String getEmail() {
        return email;
    }
}