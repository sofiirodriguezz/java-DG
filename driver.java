public class driver {

    private String name;
    private vehiculo vehiculo;

    public driver(String name, vehiculo vehiculo){
        this.name = name;
        this.vehiculo= vehiculo;
    }

    public void setVehiculo(vehiculo vehiculo){
        this.vehiculo = vehiculo;
    }

    public void howMuch(double distancia){
        System.out.println("este viaje te va a costar $" + this.vehiculo.calcularPresupuesto(distancia));
    }
}
