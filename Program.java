import java.util.*;

public class Program {
    public static void main(String[] args) {
        List raw = new ArrayList();   // rawtypes warning
        raw.add("x");                 // unchecked warning
        System.out.println(raw);
    }
}