import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;

record Pos(int x, int y) {}

private static int search(ArrayList<Pos> list) {

    int count = 0;
    Pos current = null;
    int side = 0;
    for(int i=0; i<list.size(); i++) {
        current = list.get(i);
        for(int j=0; j<current.y; j++) {
            side = current.y - j;
            for (int k=0; k<side; k++) {
                if (list.contains(new Pos(current.x - side + k, current.y - k))) {
                    //System.out.println(current.x + ", " + current.y + ", " + j);
                    if (list.contains(new Pos(current.x - side + 2*k, current.y - side)) 
                        && list.contains(new Pos(current.x + k, current.y - (side - k)))) {
                        //System.out.println(current.x + ", " + current.y + ", " + j);
                        count +=1;
                    }                
                }
            }
        }
    }
    return count;
}

public static void main() throws FileNotFoundException {

    String file = "adventthree.txt";
    Scanner sc1 = new Scanner(new File(file));
    int length = 0;
    while(sc1.hasNextLine()) {
        sc1.nextLine();
        length += 1;
    }
    sc1.close();
    Scanner sc2 = new Scanner(new File(file));
    String[] map = new String[length];
    ArrayList<Pos> list = new ArrayList<Pos>();
    for(int i=0; i<length; i++) {
        map[i] = sc2.nextLine();
        //System.out.println(i + ": " + map[i]);
    }
    sc2.close();
    for(int i=0; i<length; i++) {
        for(int j=0; j<map[i].length(); j++) {
            if (map[i].charAt(j) == '#') {
                list.add(new Pos(j,i));
            }
        }
    }
    int count = search(list);
    System.out.println(count);
    
}