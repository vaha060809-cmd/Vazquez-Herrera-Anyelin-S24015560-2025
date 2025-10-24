import java.util.Scanner;
class Descuento{
	public static void main(String args[]){
	Scanner sc= new Scanner(System.in);
	double descuento, ci, cf;
	System.out.println("Ingresa tu compra inicial: ");
	ci = sc.nextDouble( );
	descuento=(ci*15)/100;
	 cf=ci - descuento ;
	System.out.println( " RECEPCION" );
 	System.out.println( " El monto de tu compra inicial es:" + ci + " \nTu descuento de 15% es: " + descuento + " \nTotal a pagar:" + cf );
	}
}