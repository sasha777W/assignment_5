import java.util.ArrayList;
import java.util.List;

public class TreeDrawer {
    private static final String TREE_ELEMENT = "*";

    public static void main(String[] args) {
        if (isInvalidArgs(args)) {
            System.err.println("wrong arguments format");
            return;
        }

        try {
            int height = Integer.parseInt(args[0]);
            TreeDrawer drawer = new TreeDrawer();
            List<String> tree = drawer.draw(height);

            for (String line : tree)
                System.out.println(line);

        } catch (NumberFormatException e) {
            System.err.println("wrong number type for height");
        }
    }

    private static boolean isInvalidArgs(String[] args) {
        return args.length != 1 || args[0] == null || args[0].isEmpty();
    }

    public List<String> draw(int height) {
        List<String> rows = new ArrayList<>();

        if (height < 0) {
            System.err.println("height can't be less than 0");
        }

        if (height == 0) {
            rows.add(drawLine(1, 1));
            return rows;
        }

        int middle = (height + 1) / 2;
        int maxWidth = 2 * middle - 1;

        int nStars = 1;

        for (int i = 0; i < height - 1; i++) {
            if (i % 2 != 0) {
                nStars += 2;
            }

            String line = drawLine(nStars, maxWidth);
            rows.add(line);
        }
        rows.add(drawLine(1, maxWidth));

        return rows;
    }

    private String drawLine(int stars, int maxWidth) {
        StringBuilder sb = new StringBuilder();

        int spaces = (maxWidth - stars);

        sb.append(drawWhiteSpaces(spaces / 2));
        sb.append(drawStars(stars));
        sb.append(drawWhiteSpaces(spaces / 2));

        return sb.toString();
    }

    private String drawStars(int stars) {
        String res = "";
        for (int i = 0; i < stars; i++)
            res += TREE_ELEMENT;

        return res;
    }

    private String drawWhiteSpaces(int numOfSpaces) {
        String res = " ";
        for (int i = 0; i < numOfSpaces; i++)
            res += (" ");

        return res;
    }

}