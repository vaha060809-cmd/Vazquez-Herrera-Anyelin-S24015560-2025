import java.util.Scanner;
class Llamada{
	public static void main(String[] args){
	Scanner sc= new Scanner(System.in);
	int min;
	double costo;
	System.out.print("Ingrese la duración de la llamada (en minutos): ");
        	min = sc.nextInt();
	
		if(min<=3){
		costo=10.0;
		}else{
		costo=10.0+ (min-3)*1.0;	
		}
	System.out.println( "La llamada realizada tuvo una duracion de: " + min  );
	
	System.out.println( " Tu costo por tu llamada realizada es: " + costo  );
	}
}