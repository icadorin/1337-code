/*
242. Valid Anagram

Dadas duas strings s e t, retorne true se t é um anagrama de s,
e false caso contrário.

Um anagrama é uma palavra formada ao reorganizar as letras de outra,
usando exatamente os mesmos caracteres na mesma quantidade.

Exemplo 1:
Entrada: s = "anagram", t = "nagaram"
Saída: true

Exemplo 2:
Entrada: s = "rat", t = "car"
Saída: false

Restrições:
- 1 <= s.length, t.length <= 5 * 10^4
- s e t consistem apenas de letras minúsculas do alfabeto inglês.
*/
import java.util.Arrays;

public class Anagram {
    public static void main(String[] args) {
        String s = "anagram";
        String t = "nagaram";
        
        System.out.println(charSum(s, t));
    }

    public static boolean loop(String s, String t) {
        StringBuilder buff = new StringBuilder(t);

        outer:
        for (int i = 0; i < s.length(); i++) {
            for (int j = 0; j < buff.length(); j++) {
                if (s.charAt(i) == buff.charAt(j)) {
                    buff.deleteCharAt(j);
                    continue outer;
                }
            }
        }

        if (!buff.isEmpty()) {
            return false;
        }

        return true;
    }

    public static boolean compare(String s, String t) {
        char firstArr[] = s.toCharArray();
        char secondArr[] = t.toCharArray();

        Arrays.sort(firstArr);
        Arrays.sort(secondArr);

        if (!Arrays.equals(firstArr, secondArr)) {
            return false;
        }

        return true;
    }

    // Solução gerada por IA; solução mais eficiente para resolução do problema

    public static boolean charSum(String s, String t) {
        int[] count = new int[26];

        // conta s
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
        }

        // desconta t
        for (int i = 0; i < t.length(); i++) {
            count[t.charAt(i) - 'a']--;
        }

        // verifica
        for (int i = 0; i < 26; i++) {
            if (count[i] != 0) {
                return false;
            }
        }

        return true;
    }
}