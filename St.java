public class St {

    static String validate(int sy, int dia) {
        if (sy < 90 || dia < 60) {
            return "Low";
        } else if (sy >= 140 || dia >= 90) {
            return "High";
        } else if (sy >= 120 || dia >= 80) {
            return "At risk";
        } else {
            return "Normal";
        }
    }

    public static void main(String[] args) {
        int[][] input = {
                {110, 70},
                {130, 70},
                {80, 70},
                {150, 70},
                {140, 90},
                {90, 40},
                {120, 80}
        };

        String[] expected = {
                "Normal",
                "At risk",
                "Low",
                "High",
                "High",
                "Low",
                "At risk"
        };

        int pass = 0;

        for (int i = 0; i < input.length; i++) {
            int sy = input[i][0];
            int dia = input[i][1];
            String result = validate(sy, dia);

            System.out.println("Case " + (i + 1) + " (" + sy + "," + dia + ") = " + result
                    + " | expected = " + expected[i]);

            if (result.equals(expected[i])) {
                pass++;
            }
        }

        System.out.println("Pass " + pass + "/" + input.length);
    }
}
