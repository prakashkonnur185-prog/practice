public class student {
    String name;
    int marks;
    student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }
    class marks implements Comparable<marks> {
        int mark;
        marks(int mark) {
            this.mark = mark;
        }
        @Override
        public int compareTo(marks other) {
            return Integer.compare(this.mark, other.mark);
        }
        public static void main(String[] args) {
            Map<Integer, student> students = new HashMap<>();
    }
}
