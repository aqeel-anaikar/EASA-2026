import java.util.*;
public class colls {
    public static void main(String[] args) {
        ArrayList ar = new ArrayList<>();
        ar.add("Rangesh");
        ar.add(36);
        ar.add(8.7);
        ar.add('c');
        ar.set(2, "hi");
        // ar.remove("Rangesh");
        // ar.clear();
        System.out.println(ar.indexOf("Rangesh"));
        System.out.println(ar.get(1));
        System.out.println(ar);

    }
}
