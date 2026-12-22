//Kan Yekaterina
//IT-2614
public class Student {
    private String name;
    private int bagSize;
    private Locker locker;

    public Student(String n, int s) {
        if (n == null || n.trim().isEmpty()) {
            throw new IllegalArgumentException("student name cannot be empty");
        }

        if (s < 1 || s > 100) {
            throw new IllegalArgumentException("a bag must have 1-100 l");
        }

        name = n;
        bagSize = s;
        locker = null;
    }

    public void setBagSize(int s) {
        if (s < 1 || s > 100) {
            throw new IllegalArgumentException("a bag must have 1-100 l");
        }

        if (locker != null && s > locker.getSize()) {
            throw new IllegalArgumentException("the bag does not fit the locker");
        }

        bagSize = s;
    }

    public String getName() {
        return name;
    }

    public int getBagSize() {
        return bagSize;
    }

    public Locker getLocker() {
        return locker;
    }

    public void setLocker(Locker x) {
        locker = x;
    }
}