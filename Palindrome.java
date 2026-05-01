/*
Palíndromo Válido

Dada uma string s, determine se ela é um palíndromo,
considerando apenas caracteres alfanuméricos e ignorando diferenças entre maiúsculas e minúsculas.

Retorne true se for um palíndromo, ou false caso contrário.

Exemplo 1:
Entrada: s = "A man, a plan, a canal: Panama"
Saída: true
Explicação: "amanaplanacanalpanama" é um palíndromo.

Exemplo 2:
Entrada: s = "race a car"
Saída: false
Explicação: "raceacar" não é um palíndromo.

Exemplo 3:
Entrada: s = " "
Saída: true
Explicação: após remover caracteres não alfanuméricos, a string fica vazia (""),
e uma string vazia é considerada um palíndromo.

Restrições:
- 1 <= s.length <= 2 * 10^5
- s contém apenas caracteres ASCII imprimíveis.
*/

public class Palindrome {
    
    public static void main(String[] args) {
        String str = "A man, a plan, a canal: Panama"
            .replace(" ", "")
            .replace(",", "")
            .replace(":", "")
            .toLowerCase();

        System.out.println(loop(str));
    }

    public static boolean loop(String str) {
        for (int i = 0, j = str.length() - 1; i < j; i++, j--) {

            if (str.charAt(i) != str.charAt(j)) {
                return false;
            }
        }

        return true;
    }


    // Soluções geradas por IA
    // Cobre todos os casos de caracteres não alfanuméricos, soluciona o problema de maneira mais precisa.
    // Usando 2 ponteiros

    public static boolean isPalindromeIA1(String str) {
        int i = 0;
        int j = str.length() - 1;

        while (i < j) {

            char left = str.charAt(i);
            char right = str.charAt(j);

            // pula não alfanuméricos da esquerda
            if (!Character.isLetterOrDigit(left)) {
                i++;
                continue;
            }

            // pula não alfanuméricos da direita
            if (!Character.isLetterOrDigit(right)) {
                j--;
                continue;
            }

            // compara ignorando case
            if (Character.toLowerCase(left) != Character.toLowerCase(right)) {
                return false;
            }

            i++;
            j--;
        }

        return true;
    }

    // Invertendo a String

    public static boolean isPalindromeIA2(String str) {

        StringBuilder clean = new StringBuilder();

        for (char c : str.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                clean.append(Character.toLowerCase(c));
            }
        }

        String original = clean.toString();
        String reversed = new StringBuilder(original)
                .reverse()
                .toString();

        return original.equals(reversed);
    }
}
