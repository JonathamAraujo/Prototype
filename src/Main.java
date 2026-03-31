import java.util.ArrayList;
import java.util.List;


public class Main {
    public static void main(String[] args) {

        Questao questao= new Questao("Q0", "?", 1);
        Questao questao1= questao.copiar();
        questao1.setId("Q1");
        questao1.setPontos(3);
        Questao questao2=questao.copiar();
        questao2.setId("Q2");
        questao2.setPontos(3);
        Questao questao3=questao.copiar();
        questao3.setId("Q3");
        questao3.setPontos(4);

        Prova provaBase= new Prova("Prova SQL - Template", "TEMPLATE", "2026-03-10", "BASE", List.of(questao1, questao2, questao3));
        provaBase.printResumo();

        Prova prova1= provaBase.copiar();
        prova1.setTitulo("Prova 1");
        prova1.setTurma("2o INFO A");
        prova1.setData("2026-03-20");
        prova1.setVersao("V1");

        Questao questao2p1= questao2.copiar();
        questao2p1.setEnunciado("Teste: ");
        prova1.substituirQuestao("Q2", questao2p1);

        prova1.printResumo();


        Prova prova2= provaBase.copiar();
        prova1.setTitulo("Prova 1");
        prova2.setTurma("2o INFO B");
        prova2.setData("2026-03-21");
        prova2.setVersao("V1");

        Questao questao3p2=questao3.copiar();
        questao3p2.setPontos(5);
        prova2.substituirQuestao("Q3", questao3p2);

        prova2.printResumo();


        Questao questaoNova= questao1.copiar();
        questaoNova.setEnunciado("Teste copia profunda");
        prova1.substituirQuestao("Q1", questaoNova);

        provaBase.printResumo();
        prova1.printResumo();
        }
    }
