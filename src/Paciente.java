import java.util.ArrayList;
import javax.swing.JOptionPane;


public class Paciente {

    private String nome;
    private int idade;

    private ArrayList<String> historicoMedico;

    public Paciente(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;

        this.historicoMedico = new ArrayList<>();
    }


    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }


    public void adicionarHistorico(String registro) {

        this.historicoMedico.add(registro);
    }


    public String mostrarHistorico() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n\n--- Histórico Médico ---\n");

        for (String registro : historicoMedico) {
            sb.append("- ").append(registro).append("\n");
        }
        return sb.toString();
    }
}
