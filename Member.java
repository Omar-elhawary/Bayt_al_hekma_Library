public class Member {
    private int id;
    private String name;
    private String typeName;
    private int borrowingLimit;
    private int heldCount;

    protected Member(int id, String name, String typeName, int borrowingLimit) {
        this.id = id;
        this.name = name;
        this.typeName = typeName;
        this.borrowingLimit = borrowingLimit;
        this.heldCount = 0;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getTypeName() { return typeName; }
    public int getBorrowingLimit() { return borrowingLimit; }
    public int getHeldCount() { return heldCount; }

    public boolean canBorrow() {
        return heldCount < borrowingLimit;
    }

    public void addBorrowed() {
        if (canBorrow()) {
            heldCount++;
        }
    }

    public void removeBorrowed() {
        if (heldCount > 0) {
            heldCount--;
        }
    }

    public String getSummary() {
        return typeName + " | ID: " + id + " | Name: " + name
                + " | " + getExtraDetail()
                + " | Held: " + heldCount + "/" + borrowingLimit;
    }

    public String getExtraDetail() {
        return "";
    }
}
