import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.HashMap;

// notes: if multiple keys map to the same Integer, largestValue returns the latest.

public static Integer smallestValue(HashMap<Integer, Integer> here) {
    Integer n = 0;
    Integer m = null;
    for (Integer key: here.keySet()) {
        if (m == null) {
            m = key;
            n = here.get(key);
        }
        if (here.get(key)<=n) {
            n = here.get(key);
            m = key;
        }
    }
    //System.out.println(m + ", " + n);
    return m;
}

public static void main() throws FileNotFoundException{

    ArrayList<Integer> list = new ArrayList<Integer>();
    HashMap<Integer,Integer> map = new HashMap<Integer, Integer>();
    Integer j = 0;
    ArrayList<Integer> result = new ArrayList<Integer>();
    Integer product = 1;
    File file = new File("C:/Users/elect/vscode101/adventone.txt");
    Scanner scanner = new Scanner(file);
    while(scanner.hasNextLine() == true) { //getting integers from list
        list.add(Integer.valueOf(scanner.nextLine()));
    }
    scanner.close();
    for(int i=0; i<list.size(); i++) { //mapping integers to their counts
        if (!map.containsKey(list.get(i))) {
            map.put(list.get(i), 1);
        }
        else {
            j = map.get(list.get(i));
            map.put(list.get(i), j+1);
        }
    }
    for (int i=0; i<3; i++) {
        Integer m = smallestValue(map);
        map.remove(m);
        result.add(m);
    }
    for(int i=0; i<result.size(); i++) {
         product = product*result.get(i); 
         //System.out.println(product);
    }
    System.out.println(product);
}
