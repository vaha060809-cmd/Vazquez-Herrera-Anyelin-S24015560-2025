import java.util.Scanner;
class Estudiantes{
	public static void main(String args[]){
	Scanner sc= new Scanner(System.in);
	int estudiantes, hombres, mujeres;
	double porcentajeh, porcentajem;
	System.out.println( "Ingresa el numero de alummnas mujeres: ");
	mujeres = sc.nextInt( );
	System.out.println( "Ingresa el numero de alumnos hombres: ");
	hombres = sc.nextInt( );
	estudiantes=mujeres+hombres;
	porcentajeh = (hombres * 100 ) / estudiantes;
	porcentajem = (mujeres * 100 ) / estudiantes;
	System.out.println( "==============SALON DE ESTUDIANTES============== ");
	System.out.println( "Total de estudiantes son: " + estudiantes );
	System.out.println( "El numero de estudiantes mujeres son:" + mujeres + " Su porcentaje es: " + porcentajem );
	System.out.println( "El numero de estudiantes hombres son:" + hombres + " Su porcentaje es: " + porcentajeh ) ;
	}
}