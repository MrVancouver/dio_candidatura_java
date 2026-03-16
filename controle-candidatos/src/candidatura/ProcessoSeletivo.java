package candidatura;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class ProcessoSeletivo {
    public static void main(String[] args) {
        String [] candidatos = {"FELIPE","MARCIA","JOÃO","JONAS","RAPHAEL","THALLES","MARCELO","GABRIEL","PEDRO","LUCAS"};
        for (String candidato: candidatos){
            entrandoEmContato(candidato);
        }
    }


    static void selecaoCandidatos(){
        String [] candidatos = {"FELIPE","MARCIA","JOÃO","JONAS","RAPHAEL","THALLES","MARCELO","GABRIEL","PEDRO","LUCAS"};
        int candidatos_selecionados = 0;
        int candidato_atual = 0;
        double salario_base = 2000.0;
        while(candidatos_selecionados < 5 && candidato_atual < candidatos.length){
            String candidato = candidatos[candidato_atual];
            double salarioPretendido = valorPretendido();
            System.out.println("O candidato " + candidato + " solicitou um salário de: " + salarioPretendido);
            if (salario_base >= salarioPretendido){
                System.out.println("O candidato "+ candidato +" foi selecionado para a vaga.");
                candidatos_selecionados++;
            }
            else{
                System.out.println("O candidato "+ candidato +" não foi selecionado. ");
            }
            candidato_atual++;

        }
    }
    static void analisarCandidato(double salarioPretendido){
        double salarioBase = 2000.0;
        if(salarioBase > salarioPretendido){
            System.out.println("Ligar para o candidato.");
        }
        else if(salarioBase == salarioPretendido){
            System.out.println("Ligar para o candidato com contra-proposta.");
        }
        else{
            System.out.println("Aguardando o resultado dos demais candidatos.");
        }

    }
    static void entrandoEmContato(String candidato){
        int tentativasRealizadas = 1;
        boolean continuarTentando = true;
        boolean atendeu = false;

        do{
            atendeu = atender();
            continuarTentando = !atendeu;
            if(continuarTentando)
                tentativasRealizadas++;
            else
                System.out.println("Contato Realizado com sucesso.");
        }while(continuarTentando && tentativasRealizadas < 3);
        if(atendeu)
            System.out.println("Conseguimos realizar contato com o candidato "+candidato+" em "+tentativasRealizadas+" tentativas.");
        else
            System.out.println("Não conseguimos contato com o candidato "+candidato+". Número de tentativas máximas alcançada.");
    }

    static double valorPretendido(){
        return ThreadLocalRandom.current().nextDouble(1800,2200);
    }
    static boolean atender(){
        return new Random().nextInt(3) == 1;
    }
}
