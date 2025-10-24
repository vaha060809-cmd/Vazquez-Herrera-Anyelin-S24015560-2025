import java.util.Scanner;
public class Conversion{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	System.out.println( "Ingresa la cantidad de metros a convertir " );
	double metros=0, pulgadas=39.37, pies=3.28;
	metros=sc.nextDouble( );
	pulgadas=metros*pulgadas;
	pies=pies*metros;
	System.out.println( " Conversion de metros "); 	
	System.out.println( " Los metros son: " + metros);
	System.out.println( " La convercion de metros a pulgadas es: " + pulgadas);
	System.out.println( " La convercion de metros a pies es: " + pies);
	}
}