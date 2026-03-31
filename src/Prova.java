import java.util.ArrayList;
import java.util.List;

public class Prova {
    private String titulo;
    private String turma;
    private String data;
    private String versao;
    private List<Questao> questoes;

    public Prova(String titulo, String turma, String data, String versao, List<Questao> questoes) {
        this.titulo=titulo;
        this.turma=turma;
        this.data=data;
        this.versao=versao;
        this.questoes=questoes;
    }

    public Prova copiar(){
        return new Prova(
                this.titulo=titulo,
                this.turma=turma,
                this.data=data,
                this.versao=versao,
                new ArrayList<>(this.questoes)
        );
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public void setTurma(String turma) {
        this.turma = turma;
    }
    public void setData(String data) {
        this.data = data;
    }
    public void setVersao(String versao) {
        this.versao = versao;
    }
    public void addQuestoes(List<Questao> questoes) {
        this.questoes = questoes;
    }

    public void substituirQuestao(String id, Questao nova){
        for (int i = 0; i < questoes.size(); i++) {
            if (questoes.get(i).getId().equals(id)) {
                questoes.set(i, nova);
                break;
            }
        }
    }

    public int totalPontos(){
        int soma=0;
        for(Questao q :questoes){
            soma+=q.getPontos();
        }
        return soma;
    }

    public void printResumo(){
        System.out.printf("""
                %s
                %s
                %s
                %s
                Total de Pontos: %d
                """, titulo, turma, data, versao, totalPontos());
        for (Questao q: questoes){
            System.out.println(q.toString());

            }
        }
    }

