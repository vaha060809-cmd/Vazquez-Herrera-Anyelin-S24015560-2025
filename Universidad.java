import java.util.Scanner;
public class Universidad{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	double calificacion;
	System.out.println("Ingresa tu calificacion de 0 a 5");
	calificacion=sc.nextDouble();
	
		if( calificacion<=1.0){
			System.out.println( " Tu nota es :  P ");
		}else if (calificacion>=1.1 && calificacion<=2.0){
			System.out.println( " Tu nota es :  M ");
		}else if (calificacion>=2.1 && calificacion<=2.9){
			System.out.println( " Tu nota es :  R ");
		}else if (calificacion>=3.0 && calificacion<=4.0){
			System.out.println( " Tu nota es :  B ");
		}else if (calificacion>=4.1 && calificacion<=5.0){
			System.out.println( " Tu nota es : E ");
		}else{
			if(calificacion>5.0);
			System.out.println( " Ingresa un numero valido. " );
		}
	}
}