import javax.swing.JOptionPane;

public class PacienteInternado extends Paciente {

    private int numeroLeito;
    private int diasInternacao;


    public PacienteInternado(String nome, int idade, int numeroLeito, int diasInternacao) {

        super(nome, idade);
        this.numeroLeito = numeroLeito;
        this.diasInternacao = diasInternacao;
    }

    public int getNumeroLeito() {
        return numeroLeito;
    }

    public int getDiasInternacao() {
        return diasInternacao;
    }

    public void aumentarDias(int dias) {
        int novoTotal = this.diasInternacao + dias;


        if (novoTotal <= 30) {
            this.diasInternacao = novoTotal;
            JOptionPane.showMessageDialog(null, dias + "Dias de internação ");
        } else {

            this.diasInternacao = 30;
            JOptionPane.showMessageDialog(null, "Ultimo dia de internação " + dias);
        }
    }

    public void mostrarInfo() {

        String infoBasica = "\n\n--------- Informações do Paciente ---------\n" +
                "\nNome: " + getNome() +
                "\nIdade: " + getIdade() +
                "\nLeito: " + this.numeroLeito +
                "\nDias de internação: " + this.diasInternacao + "\n" +
                "--------- ********************** ---------";

        String historicoCompleto = mostrarHistorico();

        String mensagem = infoBasica + historicoCompleto;

        JOptionPane.showMessageDialog(null, mensagem);
    }
}