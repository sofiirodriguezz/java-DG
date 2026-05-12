
import java.util.HashSet;
import java.util.Set;

public class curso {
    private Integer id;
    private String materia;
    private Set<estudiante> estudianteSet;

    public curso(Integer id, String materia){
        this.id= id;
        this.materia= materia;
        estudianteSet = new HashSet<>();
    }

    public void addEstudiante(estudiante estudiante){
        estudianteSet.add(estudiante);
    }
    public Integer getId(){
        return this.id;
    }
    public String getMateria(){
        return this.materia;
    }
}
