/** Week 8 — recursion searches course codes. */
public class TimetableSearch {
    static int find(String[] codes, String target, int index) {
        if (index == codes.length) return -1;
        if (codes[index].equals(target)) return index;
        return find(codes, target, index + 1);
    }
    public static void main(String[] args) {
        String[] codes = {"26SC1101E", "26SC2102", "26SC2103"};
        int position = find(codes, "26SC2103", 0);
        System.out.println("Course index: " + position);
    }
}
