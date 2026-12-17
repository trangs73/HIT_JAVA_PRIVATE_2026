package org.example.dto;

public class CustomerDTO {
    private String id;
    private String name;
    private String phone;

    public CustomerDTO(String id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    public CustomerDTO() {
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }
}
