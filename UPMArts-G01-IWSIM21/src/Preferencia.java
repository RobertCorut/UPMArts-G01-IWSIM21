
public class Preferencia {

    private DISCIPLINA disciplina;
    private Integer nivel;

    public Preferencia(DISCIPLINA disciplina, Integer nivel) {
        this.disciplina = disciplina;
        this.nivel = nivel;
    }

    public DISCIPLINA getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(DISCIPLINA disciplina) {
        this.disciplina = disciplina;
    }

    public Integer getNivel() {
        return nivel;
    }

    public void setNivel(Integer nivel) {
        this.nivel = nivel;
    }
}
