public abstract class vehiculo {

    private static Double PRICE_PER_KM = 100.0;

    private String licencia;
    private String color;
    
    public vehiculo(String licencia, String color){
        this.licencia= licencia;
        this.color= color;
    }

    public double calcularPresupuesto(double distanciaInKm){
        return distanciaInKm*PRICE_PER_KM;

    }
    
}
