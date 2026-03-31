public class Questao {

    private String id;
    private String enunciado;
    private int pontos;

    public Questao(String id, String enunciado, int pontos){
        this.id=id;
        this.enunciado=enunciado;
        this.pontos=pontos;
    }

    public Questao copiar(){
        return new Questao(
                this.id=id,
                this.enunciado=enunciado,
                this.pontos=pontos
        );
    }

    @Override
    public String toString() {
        return "ID: "+ id + " Enunciado: "+ enunciado + " Pontos: "+ pontos;
    }

    public String getId() {
        return id;
    }

    public int getPontos() {
        return pontos;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setEnunciado(String enunciado) {
        this.enunciado = enunciado;
    }

    public void setPontos(int pontos) {
        this.pontos = pontos;
    }
    }

