

public class main{

    public static void main(String[] args) {

        // vehiculo vehiculoStandard = new vehiculoStandard("123", "red");
        // vehiculo vehiculoDeluxe = new vehiculoDeluxe("456","green", 3);

        // driver driver = new driver("nicoles", vehiculoStandard);

        // driver.howMuch(10.0);
        // driver.howMuch(66.0);

        // driver.setVehiculo(vehiculoDeluxe);

        // driver.howMuch(30.0);
    
    //ARRAY Y SETS
    // creation

    // List<Integer> numbList = new ArrayList();
    // Set<Integer> numbSet = new HashSet<>();
    
    //add
    // numbList.add(9);
    // numbList.add(3);
    // numbList.add(6);
    // numbList.add(3);
    // numbSet.add(9);
    // numbSet.add(3);
    // numbSet.add(6);
    // numbSet.add(3);// no permite duplicados

    //size 
    // System.out.println(numbList.size());
    // System.out.println(numbSet.size());

    //get

    // numbList.get(1);

    //iter

    // for (Integer number : numbList) {
    //     System.out.println(number);
    // }

    // System.out.println(numbList);
    // System.out.println(numbSet);

    // List<Integer> numberList = new ArrayList<>();

    // numberList.add(5);
    // numberList.add(6);
    // numberList.add(3);
    // numberList.add(1);
    // numberList.add(4);
    // numberList.add(7);

    // numberList.sort(null); 

    // List<worker> workersList = new ArrayList<>();

    // workersList.add(new worker("juan", 10));
    // workersList.add(new worker("maria", 15));
    // workersList.add(new worker("julian", 2));


    // workersList.sort(null);
    // System.out.println(workersList);

    // Map<String,String> countryCaps = new HashMap<>();

    // countryCaps.put("Arg","Bs As");
    // countryCaps.put("Colombia","Bogota");
    // countryCaps.put("Uruguay","Montevideo");
    // countryCaps.put("Francia","Paris");

    // System.out.println(countryCaps);

    // countryCaps.remove("Francia");
    // System.out.println(countryCaps);

//     Map<Integer,student> studentMap = new HashMap<>();

//     studentMap.put(1, new student(1, "juan", 7.4));
//     studentMap.put(2, new student(2, "maria", 9.4));
//     studentMap.put(3, new student(3, "sebastian", 10.0));

// System.out.println(studentMap);

// List<Integer> numbList = new ArrayList<>();

// numbList.add(2);
// numbList.add(5);



// System.out.println(numbList.get(1));

// try {
//     numbList.get(5);
// } catch (Exception e) {
//     e.printStackTrace();
// }

// carrito carrito = new carrito();

// try {
// carrito.addProduct(new product("remera", 100.0));
// carrito.addProduct(new product("pantalon", 200.0));
// carrito.addProduct(null);

// } catch (Exception e) {
//     e.printStackTrace();
// }

universidad universidad =  new universidad("monster university");

universidad.generarEstudiante(1, "mike");
universidad.generarCurso(300, "algebra");

try {
    universidad.inscribirEstudiante(1, 300);

} catch (Exception e) {
    System.out.println(e.getMessage());
}



    }
}



