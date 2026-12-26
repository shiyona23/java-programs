
import java.util.Scanner;

public class Pyramidpattern {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt(Sytem.in);
       //outer loop
	//normal for loop
     */ i=1; row space4;n=5;
	i=2; row space3 n=4;
	i=3; row space2 n=3;
	i=4; row space1 n=2;
    */
	/space print
        for (int i=1;i<=n;i++) {
            for (int j=1;j<=n-i;j++) {
                System.out.print(" ");
            }
	*/ print star condition 2*i-1
	i=1 star1
	i=2 star 3;
	i=3 star 5;
	i=4 star 7;
	i=4 star 9;
	*/
            for(int j=1;j<= 2*i-1;j++) {
            System.out.print("*");
            }
            System.out.println();
        }
    }
}
