/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aulatriangulo;
import java.util.Scanner;

/**
*
* @author glbra
*/
public class AulaTriangulo {

/**
* @param args the command line arguments
*/
public static void main(String[] args) {
Scanner leia = new Scanner(System.in);

int x;
Triangulo t1 = new Triangulo();
Triangulo t2 = new Triangulo(2.0, 3.5, 5.6, 0.0);

double c1, c2;

System.out.println("Me de o valor do cateto 1:");
c1 = leia.nextDouble();

System.out.println("Me de o valor do cateto 2:");
c2 = leia.nextDouble();

t1.setC1(c1);
t1.setC2(c2);

System.out.println("Hipotenusa: " + t1.calculahipotenusa());

System.out.println("Area: " + t1.calculaArea());

}

}
