import java.util.Scanner;
public class Examen {
    public static void main (String []args){
     Scanner sc = new Scanner(System.in);
        int edad;
          int contkidh = 0;
          int contadolesch = 0;
          int contadultjh = 0;
          int contadultmh = 0;
          int contkidm = 0;
          int contadolescm = 0;
          int contadultjm = 0;
          int contadultmm = 0;
          char genero = 0;
          char respuesta = 0;
          int contp = 0;

          while (respuesta != 'S'){
            System.out.println("Ingresa tu genero (H/M)");
          genero = sc.next().charAt(genero);

          contp +=1;

          if (genero == 'H' || genero == 'M'){
            System.out.println("Ingresa tu edad");
          edad = sc.nextInt();

          if (genero == 'H'){
          if (edad >= 1 &&  edad <=15){
            contkidh +=1;
          } else if (edad >= 16 &&  edad <=20){
            contadolesch +=1;
          } else if (edad >= 21 &&  edad <=30){ 
            contadultjh +=1;
          } else if (edad >= 31 &&  edad <=60){
            contadultmh +=1;
          }

          if (genero == 'M'){
          if (edad >= 1 &&  edad <=15){
            contkidm +=1;
          } else if (edad >= 16 &&  edad <=20){
            contadolescm +=1;
          } else if (edad >= 21 &&  edad <=30){ 
            contadultjm +=1;
          } else if (edad >= 31 &&  edad <=60){
            contadultmm +=1;
           }
         }
        }    
         System.out.println ("Para salir presionar N");
         System.out.println ("Para continuar presionar S");
         respuesta = sc.next().charAt(respuesta);

         System.out.println("niño " +contkidh);
         System.out.println("niña " +contkidm);
         System.out.println("adolescente hombre " +contadolesch);
         System.out.println("adolescente mujer "+contadolescm );
         System.out.println("Adulto " +contadultjh);
         System.out.println("Adulta "+contadultjm);
         System.out.println("Adultomayor "+contadultmh );
         System.out.println("Adultamayor " +contadultmm);

    }
    //godeck
        
          }
      }
}

    
        