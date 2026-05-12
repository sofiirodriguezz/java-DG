public class vehiculoDeluxe extends vehiculo{

    private double multiplicadorPrecio;

    public vehiculoDeluxe(String licencia, String color,  double multiplicadorPrecio){
        super(licencia, color);
        this.multiplicadorPrecio= multiplicadorPrecio;
    }

    @Override
    public double calcularPresupuesto(double distanciaInKm) {
        return super.calcularPresupuesto(distanciaInKm)* this.multiplicadorPrecio;
         
    }

    




    
}
