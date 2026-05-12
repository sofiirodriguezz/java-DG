
import java.util.HashSet;
import java.util.Set;

public class universidad {
    private String name;
    private Set<curso> cursoSet;
    private Set<estudiante> estudianteSet;

    public universidad(String name){
        this.name= name;
        cursoSet= new HashSet<>();
        estudianteSet= new HashSet<>();
    }

    public void generarEstudiante(Integer id, String name){
        estudiante estudiante= new estudiante(id, name);
        estudianteSet.add(estudiante);

    }
    public void generarCurso(Integer id, String name){
        curso curso= new curso(id, name);
        cursoSet.add(curso);
    }
    public void inscribirEstudiante (Integer idEstudiante, Integer idCurso)throws Exception{
        curso curso = findCurso(idCurso);
        estudiante estudiante = findEstudiante(idEstudiante);
        if(curso== null){
            throw new cursoNoEncontradoExcepcion(idCurso + " no es valido");
        }
        if(estudiante==null){
            throw new estudianteNoEncontradoExcepcion(idEstudiante+" no es valido");
        }
        curso.addEstudiante(estudiante);
        System.out.println(estudiante.getName() + " has sido inscripto a " + curso.getMateria());

    }

    private curso findCurso(Integer cursoId){
        curso buscoCurso = null;
        for (curso curso: cursoSet){
            if(curso.getId().equals(cursoId)){
                buscoCurso= curso;

            }
        }
        return buscoCurso;
    }

    private estudiante findEstudiante(Integer estudianteId){
        estudiante buscoEstudiante = null;
        for(estudiante estudiante:estudianteSet){
            if(estudiante.getId().equals(estudianteId)){
                buscoEstudiante= estudiante;
            }
        }
        return buscoEstudiante;
    }
}
