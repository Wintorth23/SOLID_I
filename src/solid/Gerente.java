/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package solid;

/**
 *
 * @author jepeh
 */
public class Gerente implements IVendedor, IDesarrollador {
    @Override
    public void realizarVenta() { System.out.println("Gerente vendiendo..."); }
    @Override
    public void escribirCodigo() { System.out.println("Gerente revisando código..."); }
}
