public class DVD extends LibraryItem {
    private int durationMinutes;

    public DVD(int id, String title, int durationMinutes) {
        super(id, title, "DVD", 1.00);
        this.durationMinutes = durationMinutes;
    }

    @Override
    public String getExtraDetail() {
        return "Duration: " + durationMinutes + " minutes";
    }
}
