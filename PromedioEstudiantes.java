import java.util.Scanner;
	class PromedioEstudiantes{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	double mat1=0, mat2=0, mat3=0, promediof;
	System.out.println( "Ingresa la calificacion de tu primera materia: " );
	mat1=sc.nextDouble( );
	System.out.println( "Ingresa la calificacion de tu segunda materia: " );
	mat2=sc.nextDouble( );
	System.out.println( "Ingresa la calificacion de tu tercera materia: " );
	mat3=sc.nextDouble( );
	promediof=(mat1 + mat2 + mat3)/3;
	System.out.printf( "Tu promedio general : " + " %.2f", + promediof );
	}
}