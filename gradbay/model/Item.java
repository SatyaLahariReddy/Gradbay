package gradbay.model;

public class Item {
    private int id;
    private String itemName;
    private String category;
    private double price;
    private String condition;
    private String description;
    private String imagePath;
    private String sellerEmail;
    private String sellerName;
    private String sellerPhone;

    public Item(int id, String itemName, String category, double price, String condition,
                String description, String imagePath, String sellerEmail,
                String sellerName, String sellerPhone) {
        this.id = id;
        this.itemName = itemName;
        this.category = category;
        this.price = price;
        this.condition = condition;
        this.description = description;
        this.imagePath = imagePath;
        this.sellerEmail = sellerEmail;
        this.sellerName = sellerName;
        this.sellerPhone = sellerPhone;
    }

    // Getters
    public int getId() { return id; }
    public String getItemName() { return itemName; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public String getCondition() { return condition; }
    public String getDescription() { return description; }
    public String getImagePath() { return imagePath; }
    public String getSellerEmail() { return sellerEmail; }
    public String getSellerName() { return sellerName; }
    public String getSellerPhone() { return sellerPhone; }
}











