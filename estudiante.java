public class estudiante {
    private Integer id;
    private String name;

    public estudiante(Integer id,String name){
        this.id = id;
        this.name = name;
    }

    public Integer getId(){
        return this.id;
    }
    public String getName(){
        return this.name;
    }
}
