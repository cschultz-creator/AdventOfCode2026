import java.util.Scanner;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Collections;

private static HashSet<Integer> mod(ArrayList<Integer> code, int mod) { //returns required spots % mod

    HashSet<Integer> result = new HashSet<>();
    for (int i=0; i<code.size(); i++) {
        result.add(code.get(i) % mod);
        //System.out.println(code.get(i) % mod);
    }
    return result;

}

private static int min(String code) {

    HashSet<Integer> count = new HashSet<>();
    HashMap<Character, ArrayList<Integer>> map = new HashMap<>();
    char a = '.';
    //System.out.println(code.length());
    for (int i=0; i<code.length(); i++) {
        //System.out.println(i);
        a = code.charAt(i);
        if(a != '?') {
            if (!map.containsKey(a)) {
                map.put(a, new ArrayList<>());
            }
            map.get(a).add(i);
            //System.out.println(a + ", " + i);
        }
    }
    for (int i=1; i<=code.length(); i++) {
        for (char c: map.keySet()) {
            //HashSet<Integer> b = new HashSet<>();
            //b = mod(map.get(c), i);
            if (!Collections.disjoint(mod(map.get(c), i), count)) {
                count.clear();
                break;
            }
            count.addAll(mod(map.get(c), i));
        }  
        if (!count.isEmpty()) {
            return i;
        }
    }
    return 1; //NOTE: case s.t. all ?s
}

static public void main() throws FileNotFoundException {

    File file =  new File("adventfour.txt");
    Scanner sc = new Scanner(file);
    int count = 0;
    String[] barcodes = new String[4000];
    int c = 0;
    for (int i=0; sc.hasNextLine(); i++) {
        barcodes[i] = sc.nextLine();
        //System.out.println(barcodes[i]);
    }
    sc.close();
    //System.out.println(barcodes.length);
    for (int i=0; i<barcodes.length && barcodes[i] != null; i++) {
        //System.out.println(barcodes[i]);
        c = min(barcodes[i]);
        //System.out.println(c);
        count += c;
    }
    System.out.println(count);
}