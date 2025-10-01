/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

/**
 *
 * @author B12
 */
public class helado {
    // Atributos //
    private String sabor;
    private String tamaño;
    private double precio;
    private String tipoEnvase;
    private int calorias;
    
    
    // constructor // 
    public helado(String sabor, String tamaño, double precio, String tipoEnvase, int calorias) {
        this.sabor = sabor;
        this.tamaño = tamaño;
        this.precio = precio;
        this.tipoEnvase = tipoEnvase;
        this.calorias = calorias;
    }
    
    
    // GETTER
    public String getSabor() {
        return sabor;
    }
    
    
    // SETTER
    public void setPrecio(double precio) {
            this.precio = precio;
    }

    
    // METODOS // 
    
    // METODO 1 //
    public void mostrarInformacion() {
        System.out.println("Helado de sabor: " + sabor);
        System.out.println("Tamaño: " + tamaño);
        System.out.println("Precio: $" + precio);
        System.out.println("Tipo de envase: " + tipoEnvase);
        System.out.println("Calorías: " + calorias + " kcal");
    }
    // METODO 2 //
    public double aplicarDescuento(double porcentaje) {
        return precio - (precio * porcentaje / 100);
    }
    // METODO 3 // 
    public boolean esSaludable() {
        return calorias < 200;
    }
    // METODO 4 // 
    public void cambiarSabor(String nuevoSabor) {
        this.sabor = nuevoSabor;
    }
    // METODO 5 //
    public void aumentarPrecio(double incremento) {
        this.precio += incremento;
    }
    
}
