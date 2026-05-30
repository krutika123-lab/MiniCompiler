import java.io.*;
import java.util.*;

public class MiniCompiler {

    static Set<String> keywords = new HashSet<>(
            Arrays.asList(
                    "int",
                    "float",
                    "double",
                    "char",
                    "if",
                    "else",
                    "while",
                    "for",
                    "return"));

    public static void main(String[] args)
            throws Exception {

        BufferedReader br =
                new BufferedReader(
                        new FileReader("input.txt"));

        String line;

        while ((line = br.readLine()) != null) {

            StringTokenizer st =
                    new StringTokenizer(
                            line,
                            " ;=+-*/(){}",
                            true);

            while (st.hasMoreTokens()) {

                String token =
                        st.nextToken().trim();

                if (token.isEmpty())
                    continue;

                if (keywords.contains(token)) {

                    System.out.println(
                            token +
                            " -> KEYWORD");
                }

                else if (token.matches("\\d+")) {

                    System.out.println(
                            token +
                            " -> INTEGER");
                }

                else if (token.matches("\\d+\\.\\d+")) {

                    System.out.println(
                            token +
                            " -> FLOAT");
                }

                else if (token.matches("[a-zA-Z_][a-zA-Z0-9_]*")) {

                    System.out.println(
                            token +
                            " -> IDENTIFIER");
                }

                else if ("=+-*/".contains(token)) {

                    System.out.println(
                            token +
                            " -> OPERATOR");
                }

                else if (";".equals(token)) {

                    System.out.println(
                            token +
                            " -> SEMICOLON");
                }

                else {

                    System.out.println(
                            token +
                            " -> UNKNOWN");
                }
            }
        }

        br.close();
    }
}