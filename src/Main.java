import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("task:");


        int task = sc.nextInt();

        if (task == 1) {
            task1(sc);
        } else if (task == 2) {
            task2(sc);
        } else if (task == 3) {
            task3(sc);
        } else if (task == 4) {
            task4(sc);
        } else if (task == 5) {
            task5();
        } else {
            System.out.println("Error: choose a task from 1 to 5.");
        }

        sc.close();
    }


    private static void task1(Scanner sc) {
        int count;

        while (true) {
            System.out.print("Enter the number of lockers: ");

            if (sc.hasNextInt()) {
                count = sc.nextInt();

                if (count > 0) {
                    break;
                }
            } else {
                sc.next();
            }

            System.out.println("Error: enter a positive whole number.");
        }

        LockerRoom room = new LockerRoom(count);

        for (int i = 0; i < count; i++) {
            System.out.print("Size of locker " + (i + 1) + " (1-100): ");

            if (!sc.hasNextInt()) {
                System.out.println("Error: enter a whole number.");
                sc.next();
                i--;
                continue;
            }

            int s = sc.nextInt();

            if (!room.addLocker(s)) {
                System.out.println("Error: a locker size must be 1-100");
                i--;
            }
        }

        room.printLockers();
    }


    private static void task2(Scanner sc) {
        LockerRoom room = makeRoom();

        System.out.println("Commands: put name size | take name | status | end");

        while (sc.hasNext()) {
            String c = sc.next();

            if (c.equals("end")) {
                break;
            } else if (c.equals("put")) {
                putCommand(sc, room);
            } else if (c.equals("take")) {
                takeCommand(sc, room);
            } else if (c.equals("status")) {
                room.printLockers();
            } else {
                System.out.println("Error: unknown command");
            }
        }
    }


    private static void task3(Scanner sc) {
        LockerRoom room = makeRoom();

        System.out.println(
                "Commands: put name size | take name | where name | report | end"
        );

        while (sc.hasNext()) {
            String c = sc.next();

            if (c.equals("end")) {
                break;
            } else if (c.equals("put")) {
                putCommand(sc, room);
            } else if (c.equals("take")) {
                takeCommand(sc, room);
            } else if (c.equals("where")) {
                String n = sc.next();
                Locker x = room.find(n);

                if (x == null) {
                    System.out.println("Error: " + n + " has no locker");
                } else {
                    System.out.println(n + ": locker " + x.getNumber());
                }
            } else if (c.equals("report")) {
                room.report();
            } else {
                System.out.println("Error: unknown command");
            }
        }
    }

    private static void task4(Scanner sc) {
        String id;

        while (true) {
            System.out.print("Enter your 6-digit ID: ");
            id = sc.next();

            if (id.matches("[0-9]{6}")) {
                break;
            }

            System.out.println("Error: ID must contain exactly 6 digits.");
        }

        LockerRoom room = makeRoom();

        for (int i = 0; i < 6; i++) {
            int s = (Character.getNumericValue(id.charAt(i)) + 1) * 5;
            Student st = new Student("S" + (i + 1), s);
            putAndPrint(room, st);
        }

        room.take("S2");
        room.take("S5");

        putAndPrint(room, new Student("S7", 40));
        putAndPrint(room, new Student("S8", 15));

        room.report();
    }


    private static void task5() {
        int passed = 0;

        if (testPut(15, 2)) {
            passed++;
            System.out.println("Test 1: PASS");
        } else {
            System.out.println("Test 1: FAIL");
        }

        if (testPut(20, 2)) {
            passed++;
            System.out.println("Test 2: PASS");
        } else {
            System.out.println("Test 2: FAIL");
        }

        if (testPut(1, 1)) {
            passed++;
            System.out.println("Test 3: PASS");
        } else {
            System.out.println("Test 3: FAIL");
        }

        if (testNoLocker(100)) {
            passed++;
            System.out.println("Test 4: PASS");
        } else {
            System.out.println("Test 4: FAIL");
        }

        if (testInvalidBag(0)) {
            passed++;
            System.out.println("Test 5: PASS");
        } else {
            System.out.println("Test 5: FAIL");
        }

        if (testInvalidBag(101)) {
            passed++;
            System.out.println("Test 6: PASS");
        } else {
            System.out.println("Test 6: FAIL");
        }

        if (testSecondLocker()) {
            passed++;
            System.out.println("Test 7: PASS");
        } else {
            System.out.println("Test 7: FAIL");
        }

        if (testTake()) {
            passed++;
            System.out.println("Test 8: PASS");
        } else {
            System.out.println("Test 8: FAIL");
        }

        System.out.println("Passed: " + passed + " of 8 tests");
    }

    private static LockerRoom makeRoom() {
        int[] sizes = {10, 20, 20, 30, 50, 80};
        LockerRoom room = new LockerRoom(sizes.length);

        for (int s : sizes) {
            room.addLocker(s);
        }

        return room;
    }

    private static void putCommand(Scanner sc, LockerRoom room) {
        String n = sc.next();

        if (!sc.hasNextInt()) {
            System.out.println("Error: enter a whole number.");
            sc.next();
            return;
        }

        int s = sc.nextInt();

        try {
            Student st = new Student(n, s);
            Locker x = room.put(st);

            if (x == null) {
                if (room.find(n) != null) {
                    System.out.println("Error: " + n + " already has a locker");
                } else {
                    System.out.println("Error: no free locker for " + n);
                }
            } else {
                System.out.println(n + " -> locker " + x.getNumber()
                        + " (" + x.getSize() + " l)");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void takeCommand(Scanner sc, LockerRoom room) {
        String n = sc.next();

        if (room.take(n)) {
            System.out.println(n + " took the bag");
        } else {
            System.out.println("Error: " + n + " has no locker");
        }
    }

    private static void putAndPrint(LockerRoom room, Student st) {
        Locker x = room.put(st);

        if (x == null) {
            System.out.println("Error: no free locker for " + st.getName());
        } else {
            System.out.println(st.getName() + " -> locker " + x.getNumber()
                    + " (" + x.getSize() + " l)");
        }
    }

    private static boolean testPut(int s, int expectedNumber) {
        LockerRoom room = makeRoom();
        Locker x = room.put(new Student("Test", s));
        return x != null && x.getNumber() == expectedNumber;
    }

    private static boolean testNoLocker(int s) {
        LockerRoom room = makeRoom();
        return room.put(new Student("Test", s)) == null;
    }

    private static boolean testInvalidBag(int s) {
        try {
            new Student("Test", s);
            return false;
        } catch (IllegalArgumentException e) {
            return true;
        }
    }

    private static boolean testSecondLocker() {
        LockerRoom room = makeRoom();
        Student st = new Student("Test", 15);
        Locker first = room.put(st);
        Locker second = room.put(st);
        return first != null && second == null;
    }

    private static boolean testTake() {
        LockerRoom room = makeRoom();
        room.put(new Student("Test", 15));
        return room.take("Test") && room.find("Test") == null;
    }
}