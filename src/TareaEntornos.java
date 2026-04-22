/** Esta clase calcula el precio final de una compra aplicando
 *  descuentos según el número de productos que compre */

public class TareaEntornos {

    /** Aplica el descuento y muestra el total a pagar */

    public void aplicarDescuento(double precioProducto, int numProductos) {
        double total;
        if (numProductos > 3)
            precioProducto -= Descuento_Mas_3();

        if (numProductos != 0) {
            total = precioProducto * Descuento_Con_Productos();
            System.out.println("El total a pagar es:" + total);
            System.out.println("Enviado");
        } else {
            total = precioProducto * Descuento_Sin_Productos();
            System.out.println("El total a pagar es:" + total);
            System.out.println("Enviado");
        }
    }

    private static double Descuento_Sin_Productos() {
        return 0.95;
    }

    private static double Descuento_Con_Productos() {
        return 0.8;
    }

    private static int Descuento_Mas_3() {
        return 5;
    }
}