import java.util.Scanner;
import java.io.File;
import java.util.HashMap;

// notes: any input of a letter other than roygbv causes an error (no return statement in check)..

private static int check(HashMap<String, Integer> map) {
    String[] og = {"r","v","b","g","y","o"};
    Integer result = 0;
    int last = -6;
    for (int i=0; i<og.length; i++) {
        if (map.containsKey(og[i])){
            result += 6 - (i - last);
            result += (map.get(og[i]) -1)*6;
            last = i;
            //System.out.println("map: " + og[i] + " to " + map.get(og[i]));
            //System.out.println(result);
        }
    }
    return result;
}

public static void main() throws FileNotFoundException {

    File file = new File("test.txt");
    Scanner sc = new Scanner(file);
    String path = sc.next();
    sc.close();
    String a = "";
    Integer n = 0;
    HashMap<String,Integer> map = new HashMap<String, Integer>(); 
    map.put("r", 1);  
    //System.out.println(path);
    for (int i=0; i<path.length(); i++) { //obtains map
        a = path.substring(i,i+1);
        if (!map.containsKey(a)) {
            map.put(a, 1);
        }
        else {
            n = map.get(a);
            map.put(a, n+1);
        }
    }
    System.out.println(check(map));
}
