/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package semana_13;

/**
 *
 * @author Erikg
 */
public class AreaRectangulo {
    // Método que calcula el área de un rectángulo
    public static double calcularArea(double base, double altura) {
        double area = base * altura; // cálculo
        return area; // retorno del resultado
    }
    public static void main(String[] args) {
        double base = 5;
        double altura = 3;
        // Llamar al método
        double resultado = calcularArea(base,altura);
        // Mostrar resultado en consola
        System.out.println("El área de un rectángulo de base = "+ base +" y altura = " +altura+ " es: "+ resultado);
    }
}