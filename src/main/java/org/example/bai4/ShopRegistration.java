package org.example.bai4;

public class ShopRegistration {
    private String ownerName;
    private String idCard;
    private String shopName;
    private String businessType;

    public ShopRegistration(String ownerName, String idCard, String shopName, String businessType) {
        this.ownerName = ownerName;
        this.idCard = idCard;
        this.shopName = shopName;
        this.businessType = businessType;
    }

    public ShopRegistration() {
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getIdCard() {
        return idCard;
    }

    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }

    public String getShopName() {
        return shopName;
    }

    public void setShopName(String shopName) {
        this.shopName = shopName;
    }

    public String getBusinessType() {
        return businessType;
    }

    public void setBusinessType(String businessType) {
        this.businessType = businessType;
    }
}