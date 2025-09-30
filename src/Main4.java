import java.util.Arrays;

/**
 Дан массив целых чисел, повторяющихся элементов в массиве нет.
 Нужно преобразовать в строку, сворачивая соседние по числовому ряду числа в диапазоны.
 Примеры:

 [1,4,5,2,3,9,8,11,0] → "0-5,8-9,11"

 [3,1,5] → "1,3,5"

 [1,3,4,2] → "1-4"

 [1] → "1"

 */


public class Main4 {

    public static String compress(int[] array) {
        if (array == null || array.length == 0) {
            return "";
        }

        Arrays.sort(array); // сортируем, т.к. диапазоны должны идти по порядку

        StringBuilder result = new StringBuilder();
        int start = array[0];
        int prev = array[0];

        for (int i = 1; i < array.length; i++) {
            if (array[i] == prev + 1) {
                // продолжаем диапазон
                prev = array[i];
            } else {
                // диапазон закончился
                appendRange(result, start, prev);
                result.append(",");
                start = array[i];
                prev = array[i];
            }
        }
        // добавляем последний диапазон
        appendRange(result, start, prev);

        return result.toString();
    }


    private static void appendRange(StringBuilder sb, int start, int end) {
        if (start == end) {
            sb.append(start);
        } else {
            sb.append(start).append("-").append(end);
        }
    }


    // для проверки
    public static void main(String[] args) {
        System.out.println(compress(new int[]{1,4,5,2,3,9,8,11,0})); // "0-5,8-9,11"
        System.out.println(compress(new int[]{3,1,5}));              // "1,3,5"
        System.out.println(compress(new int[]{1,3,4,2}));            // "1-4"
        System.out.println(compress(new int[]{1}));                  // "1"
    }

}
