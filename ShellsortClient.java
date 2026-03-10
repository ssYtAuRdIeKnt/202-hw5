public class ShellsortClient {

    public static void main(String[] args) {
        String[] a = "S H E L L S O R T R O C K S".split(" ");
        int[] gaps = {4, 1};

        System.out.println("Original array:");
        ShellsortWithIncrements.show(a);

        ShellsortWithIncrements.sort(a, gaps);

        System.out.println("Sorted array:");
        ShellsortWithIncrements.show(a);

        System.out.println("Is sorted: " + ShellsortWithIncrements.isSorted(a));
    }
}