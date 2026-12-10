import jakarta.persistence.*;

@Entity
@Table(name="localidades")
public class Localidad {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name = "cod_loc")
    private String id;
    private String nombre;
    private int censo;
    private int habitantes;
    @Column(name = "nom_prov")
    private String nombreProvincia;

    public Localidad(){}

    public Localidad(String id, String nombre, int censo, int habitantes, String nombreProvincia) {
        this.id = id;
        this.nombre = nombre;
        this.censo = censo;
        this.habitantes = habitantes;
        this.nombreProvincia = nombreProvincia;
    }

    public String getId() {
       return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCenso() {
        return censo;
    }

    public void setCenso(int censo) {
        this.censo = censo;
    }

    public int getHabitantes() {
        return habitantes;
    }

    public void setHabitantes(int habitantes) {
        this.habitantes = habitantes;
    }

    public String getNombreProvincia() {
        return nombreProvincia;
    }

    public void setNombreProvincia(String nombreProvincia) {
        this.nombreProvincia = nombreProvincia;
    }

    @Override
    public String toString() {
        return "Localidad{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", censo=" + censo +
                ", habitantes=" + habitantes +
                ", nombreProvincia='" + nombreProvincia + '\'' +
                '}';
    }
}
