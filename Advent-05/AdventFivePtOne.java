import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashSet;

interface Button {
    int method(int prev);
}

record A(char a) implements Button { //[A]

    public int method(int prev) {
        int c = Character.getNumericValue(a);
        if (prev == 0) {
            return c;
        }
        return Integer.parseInt(prev + "" + c);
    }

}

record Star(char a) implements Button { // [*A]

    public int method(int prev) {
        return prev* Character.getNumericValue(a);
    }

}

record Slash(char a) implements Button { //[/A]

    public int method(int prev) {
        return prev/ Character.getNumericValue(a);
    }

}

record Arrow(char a, char b) implements Button {  //[A->B]

    public int method(int prev) {
        String result = "";
        String s = "" + prev;
        for (int i=0; i<s.length(); i++) {
            if (s.charAt(i) == a) {
                result += Character.getNumericValue(b);
            }
            else {
                result += s.charAt(i);
            }
        }
        return Integer.parseInt(result);
    }

}

record Oct() implements Button { //[oct]

    public int method(int prev) {
        String result = "";
        int a = prev;
        for (int i=0; (a/(int) Math.pow(8, i))  > 0; i++) {
            //System.out.println(result);
            result = prev % 8 + result;
            prev = prev/8;
        }
        if (result == "") {return 0;}
        return Integer.parseInt(result);
    }

}

record Bksp() implements Button { //[bksp]

    public int method(int prev) {
        String s = "" + prev;
        if (s.length() == 1) {
            return 0;
        }
        s = s.substring(0, s.length()-1);
        return Integer.parseInt(s);
    }

}

public class AdventFivePtOne {

public static void main() throws FileNotFoundException {

    File file = new File("adventfive.txt");
    Scanner sc = new Scanner(file);
    ArrayList<String> strings = new ArrayList<>();
    ArrayList<Button> buttons = new ArrayList<>();
    String a = "";
    HashSet<Integer> count = new HashSet<>();
    count.add(0);
    int result = 0;
    while(sc.hasNext()) {
        //System.out.println("test");
        strings.add(sc.next());
    }
    sc.close();
    for (int i=0; i<strings.size(); i++) {
        a = strings.get(i);
        if (a.contains("*")) {
            buttons.add(new Star(a.charAt(2)));
        }
        else if (a.contains("/")) {
            buttons.add(new Slash(a.charAt(2)));
        }
        else if (a.contains("->")) {
            buttons.add(new Arrow(a.charAt(1), a.charAt(4)));
        }
        else if (a.contains("oct")) {
            buttons.add(new Oct());
        }
        else if (a.contains("bksp")) {
            buttons.add(new Bksp());
        }
        else {
            buttons.add(new A(a.charAt(1)));
        }
        //System.out.println(a);
    }
    int current = 0;
    int prev = 0;
    for (int i=0; i<buttons.size(); i++) {
        current = 0;
        prev = 0;
        if (buttons.get(i) instanceof A || buttons.get(i) instanceof Arrow) {
            count.add(buttons.get(i).method(0));
            prev = buttons.get(i).method(0);
            //System.out.println(buttons.get(i));
            //System.out.println("prev: " + prev);
            for(int j=0; j<buttons.size(); j++) {
                current = buttons.get(j).method(prev);
                count.add(current);
                //System.out.println("current: " + current);
                for(int k=0; k<buttons.size(); k++) {
                    //System.out.println(buttons.get(k));
                    //System.out.println("k: " + buttons.get(k).method(current));
                    count.add(buttons.get(k).method(current));
                }
            }
        }
    }
    for (int i: count) {
        //System.out.println(i);
        result += i;
    }
    System.out.println(result);
    //System.out.println( new Slash('9').method(959));
}

}
