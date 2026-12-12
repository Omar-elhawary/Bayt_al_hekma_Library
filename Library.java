public class Library {
    private static final int CAPACITY = 10;

    private final LibraryItem[] items = new LibraryItem[CAPACITY];
    private final Member[] members = new Member[CAPACITY];
    private int itemCount = 0;
    private int memberCount = 0;

    public boolean addItem(LibraryItem item) {
        if (item.getId() <= 0 || item.getTitle().isBlank()) {
            System.out.println("Item not added: invalid details.");
            return false;
        }
        if (itemCount == items.length) {
            System.out.println("Item not added: the item catalogue is full.");
            return false;
        }
        if (findItem(item.getId()) != null) {
            System.out.println("Item not added: item ID " + item.getId() + " already exists.");
            return false;
        }
        items[itemCount++] = item;
        return true;
    }

    public boolean registerMember(Member member) {
        if (member.getId() <= 0 || member.getName().isBlank()) {
            System.out.println("Member not registered: invalid details.");
            return false;
        }
        if (memberCount == members.length) {
            System.out.println("Member not registered: the member register is full.");
            return false;
        }
        if (findMember(member.getId()) != null) {
            System.out.println("Member not registered: member ID " + member.getId() + " already exists.");
            return false;
        }
        members[memberCount++] = member;
        return true;
    }

    public LibraryItem findItem(int id) {
        for (int i = 0; i < itemCount; i++) {
            if (items[i].getId() == id) {
                return items[i];
            }
        }
        return null;
    }

    public Member findMember(int id) {
        for (int i = 0; i < memberCount; i++) {
            if (members[i].getId() == id) {
                return members[i];
            }
        }
        return null;
    }

    public boolean borrowItem(int memberId, int itemId) {
        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);

        if (member == null) {
            System.out.println("Cannot borrow: no member with ID " + memberId + ".");
            return false;
        }
        if (item == null) {
            System.out.println("Cannot borrow: no item with ID " + itemId + ".");
            return false;
        }
        if (!item.isAvailable()) {
            System.out.println("Cannot borrow: item " + itemId + " is already held by member "
                    + item.getBorrowerId() + ".");
            return false;
        }
        if (!member.canBorrow()) {
            System.out.println("Cannot borrow: " + member.getName() + " already holds the maximum of "
                    + member.getBorrowingLimit() + " items.");
            return false;
        }

        item.borrowBy(memberId);
        member.addBorrowed();
        return true;
    }

    public double returnItem(int memberId, int itemId, int daysLate) {
        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);

        if (member == null) {
            System.out.println("Cannot return: no member with ID " + memberId + ".");
            return -1;
        }
        if (item == null) {
            System.out.println("Cannot return: no item with ID " + itemId + ".");
            return -1;
        }
        if (daysLate < 0) {
            System.out.println("Cannot return: late days cannot be negative.");
            return -1;
        }
        if (item.isAvailable()) {
            System.out.println("Cannot return: item " + itemId + " is not borrowed.");
            return -1;
        }
        if (item.getBorrowerId() != memberId) {
            System.out.println("Cannot return: member " + memberId + " does not hold item " + itemId + ".");
            return -1;
        }

        double fee = item.calculateLateFee(daysLate);
        item.returnBy(memberId);
        member.removeBorrowed();
        return fee;
    }

    public void displayItems() {
        if (itemCount == 0) {
            System.out.println("No items in the catalogue yet.");
            return;
        }
        for (int i = 0; i < itemCount; i++) {
            System.out.println(items[i].getSummary());
        }
    }

    public void displayMembers() {
        if (memberCount == 0) {
            System.out.println("No members registered yet.");
            return;
        }
        for (int i = 0; i < memberCount; i++) {
            System.out.println(members[i].getSummary());
        }
    }
}
