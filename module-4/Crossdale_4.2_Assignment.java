/* Jeffrey Crossdale
Module 4.2
2/1/26 */
 

public class HyrulianMath {

    public static void main(String[] args) {
        // Link's Inventory
        short[] arrowsFound = {5, 15, 10}; 
        int[] rupeesFromChests = {50, 100, 20, 300}; 
        long[] expPoints = {10000L, 25000L, 15000L, 5000L, 8000L};
        double[] heartContainerHealth = {3.5, 4.0, 5.25};

        System.out.println("=== LINK'S ADVENTURE LOG ===");
        
        display("Arrows per bundle", arrowsFound, average(arrowsFound));
        display("Rupees per chest", rupeesFromChests, average(rupeesFromChests));
        display("EXP per Boss", expPoints, average(expPoints));
        display("Health per Heart", heartContainerHealth, average(heartContainerHealth));
    }

    // Overloaded Average Methods
    public static short average(short[] array) {
        int sum = 0;
        for (short n : array) sum += n;
        return (short) (sum / array.length);
    }

    public static int average(int[] array) {
        int sum = 0;
        for (int n : array) sum += n;
        return sum / array.length;
    }

    public static long average(long[] array) {
        long sum = 0;
        for (long n : array) sum += n;
        return sum / array.length;
    }

    public static double average(double[] array) {
        double sum = 0;
        for (double n : array) sum += n;
        return sum / array.length;
    }

    // A display method fit for a Hero
    public static void display(String label, Object array, double avg) {
        System.out.println("\n[ " + label.toUpperCase() + " ]");
        System.out.print("Link found: ");
        
        if (array instanceof short[]) for (short n : (short[])array) System.out.print(n + " ");
        if (array instanceof int[]) for (int n : (int[])array) System.out.print(n + " ");
        if (array instanceof long[]) for (long n : (long[])array) System.out.print(n + " ");
        if (array instanceof double[]) for (double n : (double[])array) System.out.print(n + " ");
        
        System.out.println("\nHero's Average: " + avg);
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
    }
}