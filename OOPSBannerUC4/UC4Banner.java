public class UC4Banner {

    public static void main(String[] args) {

        // Store banner lines in String array
        String[] banner = {
                "*************************************",
                "*                                   *",
                "*        WELCOME TO UC4             *",
                "*     ARRAY & LOOPS ASSIGNMENT      *",
                "*                                   *",
                "*************************************"
        };

        // Print using enhanced for-loop
        for (String line : banner) {
            System.out.println(line);
        }

        // Alternative way using String.join()
        System.out.println("\nUsing String.join():\n");
        System.out.println(String.join("\n", banner));
    }
}