import java.util.Scanner;
class Banco{
	public static void main(String args[]){
	Scanner sc= new Scanner(System.in);
	double capital=0, ganancia=2, total=0;
	System.out.println( "Ingresa la cantidad que deseas invertir: " );
	capital= sc.nextDouble( );
	ganancia= (capital * 2) / 100;
	System.out.println( " Tu ‌inversion realizada es de: " + capital +  " Y tu ganancia mensual del 2% es: " + ganancia );
	}
}