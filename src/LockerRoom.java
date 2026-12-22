public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int c) {
        if (c < 1) {
            throw new IllegalArgumentException("capacity must be positive");
        }

        lockers = new Locker[c];
        count = 0;
    }

    public boolean addLocker(int s) {
        if (count >= lockers.length || s < 1 || s > 100) {
            return false;
        }

        lockers[count] = new Locker(count + 1, s);
        count++;
        return true;
    }

    public Locker put(Student s) {
        if (s == null || s.getLocker() != null || find(s.getName()) != null) {
            return null;
        }

        Locker best = null;

        for (int i = 0; i < count; i++) {
            Locker x = lockers[i];

            if (x.isFree() && x.getSize() >= s.getBagSize()) {
                if (best == null
                        || x.getSize() < best.getSize()
                        || (x.getSize() == best.getSize()
                        && x.getNumber() < best.getNumber())) {
                    best = x;
                }
            }
        }

        if (best != null) {
            best.put(s);
        }

        return best;
    }

    public boolean take(String n) {
        Locker x = find(n);

        if (x == null) {
            return false;
        }

        x.take();
        return true;
    }

    public Locker find(String n) {
        for (int i = 0; i < count; i++) {
            Locker x = lockers[i];

            if (!x.isFree() && x.getOwner().getName().equals(n)) {
                return x;
            }
        }

        return null;
    }

    public void printLockers() {
        for (int i = 0; i < count; i++) {
            System.out.println(lockers[i]);
        }
    }

    public void report() {
        int occupied = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bagVolume = 0;
        int emptyVolume = 0;

        for (int i = 0; i < count; i++) {
            Locker x = lockers[i];
            System.out.println(x);

            if (x.isFree()) {
                freeVolume += x.getSize();
            } else {
                occupied++;
                occupiedVolume += x.getSize();
                bagVolume += x.getOwner().getBagSize();
                emptyVolume += x.getEmptySpace();
            }
        }

        System.out.println("Occupied lockers: " + occupied + " of " + count);
        System.out.println("Free volume: " + freeVolume + " l");
        System.out.println("Occupied volume: " + occupiedVolume
                + " l (bags " + bagVolume + " l, empty "
                + emptyVolume + " l)");
    }
}