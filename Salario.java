import java.util.Scanner;
public class Salario{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	double salarioanterior, salarioactual, aumento;
	System.out.println( "Ingresa tu salario anterior: " );
	salarioanterior=sc.nextDouble( );
	aumento=salarioanterior * 0.25;
	salarioactual=salarioanterior + aumento;
	System.out.println( "===============SALARIO ACTUAL=============== " );
	System.out.println( "Tu sueldo anterior era:" + salarioanterior );
	System.out.println( " El aumento de tu salario es:" + aumento ); 
	System.out.println( " Ahora tu sueldo es: " +  salarioactual );
	}
}