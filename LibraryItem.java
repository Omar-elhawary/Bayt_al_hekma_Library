public abstract class LibraryItem {
    private int id;
    private String title;
    private String typeName;
    private double dailyLateFee;
    private int borrowerId;

    protected LibraryItem(int id, String title, String typeName, double dailyLateFee) {
        this.id = id;
        this.title = title;
        this.typeName = typeName;
        this.dailyLateFee = dailyLateFee;
        this.borrowerId = 0;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getTypeName() { return typeName; }
    public int getBorrowerId() { return borrowerId; }

    public boolean isAvailable() {
        return borrowerId == 0;
    }

    public boolean borrowBy(int memberId) {
        if (memberId <= 0 || !isAvailable()) {
            return false;
        }
        borrowerId = memberId;
        return true;
    }

    public boolean returnBy(int memberId) {
        if (memberId <= 0 || borrowerId != memberId) {
            return false;
        }
        borrowerId = 0;
        return true;
    }

    public double calculateLateFee(int daysLate) {
        return dailyLateFee * daysLate;
    }

    public String getSummary() {
        String status = "Available";
        if (!isAvailable()) {
            status = "Borrowed by member " + borrowerId;
        }
        return typeName + " | ID: " + id + " | Title: " + title
                + " | " + getExtraDetail() + " | " + status;
    }

    public abstract String getExtraDetail();
}
