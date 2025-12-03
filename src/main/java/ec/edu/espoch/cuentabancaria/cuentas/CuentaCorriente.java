
package ec.edu.espoch.cuentabancaria.cuentas;

/**
 *
 * @author tatia
 */
public class CuentaCorriente extends Cuenta {
    protected float sobregiro=0;

    public CuentaCorriente(float saldo, float tasaAnual) {
        super(saldo, tasaAnual);
    }
    
    @Override
    public boolean consignar (float cantidad){
        if(sobregiro>0){
            if(cantidad>= sobregiro){
               cantidad-=sobregiro;
               sobregiro=0;
     
            }else{
                sobregiro-=cantidad;
                cantidad=0;
            }
        }
        if(cantidad>0){
            return super.consignar(cantidad);
        }
        return true;  
    }
    
    @Override
    public boolean retirar (float cantidad){
        if(cantidad<=saldo){
            saldo-=cantidad;
        }else{
            sobregiro+=(cantidad-saldo);
            saldo=0;
        }
        retiros++;
        return false;
       
    }
    
    @Override
    public float extractoMensual (float cantidad){
       super.extractoMensual(cantidad);
        return 0;
    }
    
    @Override
    public void imprimir (){
       super.imprimir();
    }

    @Override
    public String toString() {
        return "CuentaCorriente{"+ super.toString()+ "sobregiro=" + sobregiro + '}';
    }
    
}
