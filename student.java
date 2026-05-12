public class student {

    private Integer id;
    private String name;
    private double promedio;

    public student(Integer id,String name, double promedio){
        this.id=id;
        this.name= name;
        this.promedio= promedio;
    }

    @Override
    public String toString() {
        return "Student{"+"id=" +id+ ", name=" +name+ ", promedio="+promedio+ "}";
    }

    

}
