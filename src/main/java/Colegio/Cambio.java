package Colegio;

import jakarta.persistence.*;

@Entity
@Table(name = "cambios")
public class Cambio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private int id;
    @Column(name = "Tipo")
    private String tipo;
    @Column(name = "Matricula")
    private int matricula;
    @Column(name = "Incremento")
    private int incremento;

    public Cambio(int id, String tipo, int matricula, int incremento) {
        this.id = id;
        this.tipo = tipo;
        this.matricula = matricula;
        this.incremento = incremento;
    }
    public Cambio() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public int getIncremento() {
        return incremento;
    }

    public void setIncremento(int incremento) {
        this.incremento = incremento;
    }

    @Override
    public String toString() {
        return "Cambio{" +
                "id=" + id +
                ", tipo='" + tipo + '\'' +
                ", matricula='" + matricula + '\'' +
                ", incremento=" + incremento +
                '}';
    }
}
