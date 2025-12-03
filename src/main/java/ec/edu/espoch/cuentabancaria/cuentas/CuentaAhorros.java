
package ec.edu.espoch.cuentabancaria.cuentas;

/**
 *
 * @author tatia
 */
public class CuentaAhorros extends Cuenta{
    protected boolean activa;

    public CuentaAhorros(float saldo, float tasaAnual) {
        super(saldo, tasaAnual);
        this.activa=true;
    }
    @Override
    public boolean consignar (float cantidad){
        boolean resp=false;
        if(activa==true){
            resp=super.consignar(cantidad);
        }
        return resp;  
    }
    
    @Override
    public boolean retirar (float cantidad){
    boolean resp=false;
        if(activa==true){
            resp=super.retirar(cantidad);
        }
        return resp;  
    }
    
    @Override
    public float extractoMensual (float cantidad){
        
        if(retiros>4) {
            comisionMensual+=(retiros-4)*1000;
        }
        super.extractoMensual(cantidad);
        if(saldo>=10000){
            activa=true;
        }else{
            activa=false;
        }
        return 0;
    }  
    @Override
    public void imprimir (){
        super.imprimir();
       
    }

    @Override
    public String toString() {
        return "CuentaAhorros{"+ super.toString()+ "activa=" + activa + '}';
    }
    
}
