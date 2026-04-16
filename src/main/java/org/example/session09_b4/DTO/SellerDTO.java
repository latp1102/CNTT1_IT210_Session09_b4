package org.example.session09_b4.DTO;

public class SellerDTO {
    private String fullName;
    private String email;
    private String shopName;
    private String address;

    public SellerDTO() {
    }

    public SellerDTO(String fullName, String email, String shopName, String address) {
        this.address = address;
        this.email = email;
        this.fullName = fullName;
        this.shopName = shopName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getShopName() {
        return shopName;
    }

    public void setShopName(String shopName) {
        this.shopName = shopName;
    }
}
