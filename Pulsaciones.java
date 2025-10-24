import java.util.Scanner;
public class Pulsaciones{
	public static void main(String args[]){
	Scanner sc= new Scanner(System.in);
	int segundos=10, pulsaciones=0, edad=0;
	System.out.println( " Ingesa tu edad: " );
	edad=sc.nextInt( );
	pulsaciones=(220 - edad ) / segundos;
	System.out.println( " Pulsaciones de acuerdo a tu edad" );
	System.out.println( "Segun tu edad tus pulsaciones son: " + pulsaciones );
	}
}