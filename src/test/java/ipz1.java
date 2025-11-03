package test.java;
/**
 * Клас {@code ipz1} демонструє простий цикл while,
 * який виводить числа від 0 до 9 у консоль.
 *
 * <p>Цей приклад показує базовий синтаксис Java:
 * <ul>
 *     <li>Оголошення змінної</li>
 *     <li>Використання циклу while</li>
 *     <li>Виведення на екран через {@code System.out.println()}</li>
 * </ul>
 *
 * @author Ira
 * @version 1.0
 */
public class ipz1 {
    public static void main(final String[] args) {
        int i = 0;
        while (i<10){
            System.out.println(i);
            i++;
        }
    }
}
