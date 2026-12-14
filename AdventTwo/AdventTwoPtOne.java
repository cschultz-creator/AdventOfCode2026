import java.util.Scanner;
import java.io.File;

// notes: any input of a letter other than roygbv causes an error (no return statement in check)..

private static int check(String one, String two) {
    String og = "roygbvroygbv";
    if (one.equals(two)) {
        //System.out.println("equalled");
        return 6;
    }
    int a = og.indexOf(one);
    int b = og.indexOf(two);
    //System.out.println(a + ", " + b);
    if (a<b) {
        return b-a;
    }
    else {
        //System.out.println("this: " + og.substring(a,b+6));
        //System.out.println("sub: " + (b+6-a));
        return b+6-a;
    }
}

public static void main() throws FileNotFoundException {

    int d = 0;
    String one = "r";
    String two = "";
    File file = new File("adventtwo.txt");
    Scanner sc = new Scanner(file);
    String path = sc.next();
    //System.out.println(path);
    sc.close();
    two = path.substring(0,1);
    d += check(one,two);
    for (int i=2; i<path.length()+1; i++) {
        one = two;
        two = path.substring(i-1,i);
        d += check(one, two);
        //System.out.println(d);
        //System.out.println(two);
    }

    System.out.println(d);
    //want to make loop that runs through each char via scanner and counts distance between current
    //char and the next one.

}