
package ec.edu.espoch.cuentabancaria.cuentas;

/**
 *
 * @author tatia
 */
public class Cuenta {
    protected float saldo;
    protected int consignaciones=0;
    protected int retiros=0;
    protected float tasaAnual;
    protected float comisionMensual=0;

    public Cuenta(float saldo, float tasaAnual) {
        this.saldo = saldo;
        this.tasaAnual = tasaAnual;
    }
    
    public boolean consignar (float cantidad){
        saldo=saldo+cantidad;
        return false;  
    }
    
    public boolean retirar (float cantidad){
        saldo=saldo-cantidad;
        return false;
       
    }
    
    public float extractoMensual (float cantidad){
        saldo=saldo-comisionMensual;
        return 0;
       
    }
    
    public void imprimir (){
        System.out.println("Saldo "+ saldo);
        System.out.println("Consignaciones "+ consignaciones);
        System.out.println("Retiros "+retiros);
        System.out.println("Tasa Anual "+tasaAnual);
        System.out.println("Comision Mensual "+comisionMensual);
       
    }

    @Override
    public String toString() {
        return "Cuenta{" + "saldo=" + saldo + ", consignaciones=" + consignaciones + ", retiros=" + retiros + ", tasaAnual=" + tasaAnual + ", comisionMensual=" + comisionMensual + '}';
    }
    
     
}
