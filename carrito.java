
import java.util.ArrayList;
import java.util.List;

public class carrito {
    
    private List<product> productList;

    public carrito(){
        productList= new ArrayList<>();
    }

    public void addProduct(product product) throws Exception{
        if(product == null){
            throw new carritoExcepcion("no se puede agregar un nulo");
        }

        productList.add(product);
    }



}
