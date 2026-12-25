// 680610736 กันต์รพี ยาท้วม

public class HealthRecord {
    // Instance field
    private int height; // person's height in centimeters

    // Constants (static final)
    private static final int MIN_PERMITTED_HEIGHT = 30;
    private static final int MAX_PERMITTED_HEIGHT = 275;
    private static final int DEFAULT_HEIGHT = 165;

    // Class-level tracking (static)
    private static int tallestHeight = MIN_PERMITTED_HEIGHT;
    private static int shortestHeight = MAX_PERMITTED_HEIGHT;
    private static int counter = 0;      // count number of objects
    private static double averageHeight; // track average height

    // Constructor
    public HealthRecord(int height) {
        counter++;
        setHeight(height);
    }

    // Methods
    public int getHeight() {
        return this.height;
    }

    public void setHeight(int height) {
        // Validate height is within permitted range
        if (height >= MIN_PERMITTED_HEIGHT && height <= MAX_PERMITTED_HEIGHT) {
            this.height = height;

            // Update tallest and shortest heights only for valid heights
            if (this.height > tallestHeight) {
                tallestHeight = this.height;
            }
            if (this.height < shortestHeight) {
                shortestHeight = this.height;
            }
        } else {
            this.height = DEFAULT_HEIGHT;
        }

        // Update average using: y' = (y * n + x) / (n + 1)
        // Since counter was incremented in the constructor, n = counter - 1
        if (counter == 1) {
            averageHeight = this.height;
        } else {
            int n = counter - 1;
            averageHeight = (averageHeight * n + this.height) / (double) (n + 1);
        }
    }

    public static int getTallestHeight() {
        return tallestHeight;
    }

    public static int getShortestHeight() {
        return shortestHeight;
    }

    public static double getAverageHeight() {
        return averageHeight;
    }

    public String getDetails() {
        return "Height (cm): " + getHeight();
    }

    public static String getClassDetails() {
        return "The tallest height (cm): " + getTallestHeight() + "\n" +
                "The shortest height (cm): " + getShortestHeight() + "\n" +
                String.format("The average height (cm): %.2f", getAverageHeight());
    }
}