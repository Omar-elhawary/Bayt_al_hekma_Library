public class Magazine extends LibraryItem {
    private int issueNumber;

    public Magazine(int id, String title, int issueNumber) {
        super(id, title, "Magazine", 0.25);
        this.issueNumber = issueNumber;
    }

    @Override
    public String getExtraDetail() {
        return "Issue: " + issueNumber;
    }
}
