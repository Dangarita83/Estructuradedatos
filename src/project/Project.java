/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package project;

/**
 *
 * @author B12
 */
public class Project {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Creamos objetos // 
        helado helado1 = new helado("Chocolate", "Grande", 3.50, "Vaso", 250);
        helado helado2 = new helado("Fresa", "Mediano", 2.75, "Cono", 180);
        helado helado3 = new helado("Vainilla", "Pequeño", 2.00, "Copa", 150);
        
        // Imprimimos atributos //
        System.out.println("Sabor del helado elegido: " + helado1.getSabor());
        System.out.println("Precio del helado: $" + helado2.aplicarDescuento(0));
        System.out.println("¿El helado es saludable?: " + helado3.esSaludable());
        System.out.println("----------------------------------------------------------------");
        
        // imprimimos todo el objeto //
        helado1.mostrarInformacion();
        System.out.println("----------------------------------------------------------------");
        helado2.mostrarInformacion();
        System.out.println("----------------------------------------------------------------");
        helado3.mostrarInformacion();
        
    }
    
    
}
