import java.util.Scanner;
public class stringManipulator {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        String cityName;
        System.out.println("ENTER THE NAME OF YOUR FAVORITE CITY");
        cityName = read.nextLine();
        int count = cityName.length();
        System.out.println("There are "+count+" characters in "+cityName);
        System.out.println(cityName.toUpperCase());
        System.out.println(cityName.toLowerCase());


    }
}
