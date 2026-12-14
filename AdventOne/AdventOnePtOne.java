import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.HashMap;

// notes: inputs are assumed to be nonegative
//        if multiple keys map to the same Integer, largestValue returns the latest.

public static Integer[] largestValue(HashMap<Integer, Integer> here) {
    Integer n = 0;
    Integer m = 0;
    for (Integer key: here.keySet()) {
        if (here.get(key)>n) {
            n = here.get(key);
            m = key;
        }
    }
    //System.out.println(m + ", " + n);
    return new Integer[] {m, n}; //array not needed m is only useful variable.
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
            map.put(list.get(i), 0);
        }
        else {
            j = map.get(list.get(i));
            map.put(list.get(i), j+1);
        }
    }
    for (int i=0; i<3; i++) {
        Integer[] p = largestValue(map);
        map.remove(p[0]);
        result.add(p[0]);
    }
    for(int i=0; i<result.size(); i++) {
         product = product*result.get(i); 
         //System.out.println(product);
    }
    System.out.println(product);
}