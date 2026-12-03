import java.util.ArrayDeque;
import java.util.Deque;

public class lab1_1{
    public static boolean check(String str) {
        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < str.length(); i++) { //проверяем все символы в массиве
            char c = str.charAt(i);
            if (c == '(' || c == '{' || c == '['){ //если скобка открывающая кладем ее наверх стека
                stack.push(c);
            }
            else{
                if (stack.isEmpty()){ //если скобка закрывающая и у нее нет пары сразу false
                    return false;
                }
                char top = stack.pop(); //достаем скобку и сравниваем ее
                if (c == ')' && top != '(') return false;
                if (c == ']' && top != '[') return false;
                if (c == '}' && top != '{') return false;
            }
        }
        return stack.isEmpty();
    }
//    void main(){
//        System.out.println(check("{]}"));
//    }

}

