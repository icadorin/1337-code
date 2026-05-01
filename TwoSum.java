/*
1. Two Sum

Dado um array de inteiros nums e um inteiro target,
retorne os índices de dois números que somam exatamente o target.

Você pode assumir que existe exatamente uma solução,
e não pode usar o mesmo elemento duas vezes.

Você pode retornar a resposta em qualquer ordem.

Exemplo 1:
Entrada: nums = [2,7,11,15], target = 9
Saída: [0,1]
Explicação: nums[0] + nums[1] == 9

Exemplo 2:
Entrada: nums = [3,2,4], target = 6
Saída: [1,2]

Exemplo 3:
Entrada: nums = [3,3], target = 6
Saída: [0,1]

Restrições:
- 2 <= nums.length <= 10^4
- -10^9 <= nums[i] <= 10^9
- -10^9 <= target <= 10^9
- Existe exatamente uma solução válida.
*/

import java.util.HashMap;

public class TwoSum {
    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;

        for (int i : loopHash(nums, target)) {
            System.out.println(i);
        }
    }

    public static int[] loop(int[] nums, int target) {
    
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[] {i, j};
                }
            }
        }

        return new int[0];
    }

    public static int[] loopHash(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();

        for (int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];
            
            if (map.containsKey(diff)) {
                return new int[] {map.get(diff), i};
            }

            map.put(nums[i], i);
        }

        return new int[0];
    }
}
