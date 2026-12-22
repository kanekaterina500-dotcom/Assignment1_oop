//Kan Yekaterina
//IT-2614
public class Locker {
    private int number;
    private int size;
    private Student owner;

    public Locker(int n, int s) {
        if (n < 1) {
            throw new IllegalArgumentException("a locker number must be positive");
        }

        if (s < 1 || s > 100) {
            throw new IllegalArgumentException("a locker size must be 1-100");
        }

        number = n;
        size = s;
        owner = null;
    }

    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public Student getOwner() {
        return owner;
    }

    public boolean isFree() {
        return owner == null;
    }

    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }

        return size - owner.getBagSize();
    }

    public boolean put(Student s) {
        if (!isFree() || s == null || s.getLocker() != null
                || s.getBagSize() > size) {
            return false;
        }

        owner = s;
        s.setLocker(this);
        return true;
    }

    public Student take() {
        Student s = owner;

        if (s != null) {
            s.setLocker(null);
        }

        owner = null;
        return s;
    }

    @Override
    public String toString() {
        if (isFree()) {
            return "Locker " + number + " (" + size + " l): free";
        }

        return "Locker " + number + " (" + size + " l): "
                + owner.getName() + ", bag " + owner.getBagSize()
                + " l, empty " + getEmptySpace() + " l";
    }
}