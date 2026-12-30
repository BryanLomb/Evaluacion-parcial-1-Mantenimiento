/*   */
package contable;

/*   */ public class Facturacion {
	/*   */ public static double calcular(double subtotal, double descuento) {
				double subtotaldescuentado = subtotal - descuento;
		/* 4 */ return subtotaldescuentado + subtotaldescuentado * 0.15D;
		/*   */ }
	/*   */ }
/*
 * Location: /home/bryan/Downloads/PruebaCorte1/Evaluación
 * parcial/SistemaGestionContable.jar!/contable/Facturacion.class Java compiler
 * version: 8 (52.0) JD-Core Version: 1.1.3
 */