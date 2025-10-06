import javax.swing.JOptionPane;

// 3️⃣ Classe Principal: Hospital
public class Hospital {

    public static void main(String[] args) {
        // Inicializa o paciente como nulo.
        PacienteInternado pacienteAtual = null;
        boolean executando = true;

        // Laço principal do menu
        while (executando) {
            String menuPrincipal = "--------- Hospital Geral do Estado ---------\n"
                    + "1. Cadastrar Novo Paciente\n"
                    + "2. Lista de Pacientes Internados \n"
                    + "3. Sair\n\n"
                    + "-----------------------------------------"
                    + "Escolha uma opção:";

            String escolhaMenu = JOptionPane.showInputDialog(null, menuPrincipal, "Menu Principal", JOptionPane.PLAIN_MESSAGE);

            if (escolhaMenu == null) {
                executando = false;
                continue;
            }

            int escolha = 0;
            // Tenta converter a entrada do usuário para número (tratamento de erro obrigatório)
            try {
                escolha = Integer.parseInt(escolhaMenu);
            } catch (NumberFormatException e) {
                // Se a conversão falhar (usuário digitou texto ou deixou vazio)
                JOptionPane.showMessageDialog(null, "Opção inválida. Digite um número de 1 a 3.", "Erro de Entrada", JOptionPane.ERROR_MESSAGE);
                continue;
            }


            switch (escolha) {
                case 1:

                    pacienteAtual = cadastrarPaciente();
                    if (pacienteAtual != null) {
                        JOptionPane.showMessageDialog(null, "Paciente " + pacienteAtual.getNome() + " cadastrado com sucesso!");
                    }
                    break;

                case 2:

                    if (pacienteAtual == null) {
                        JOptionPane.showMessageDialog(null, "Nenhum paciente cadastrado. Escolha a Opção 1.", "Aviso", JOptionPane.WARNING_MESSAGE);
                    } else {

                        menuPacientesInternados(pacienteAtual);
                    }
                    break;

                case 3:

                    executando = false;
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opção invalida. Tente novamente.", "Erro", JOptionPane.ERROR_MESSAGE);
                    break;
            }
        }

        JOptionPane.showMessageDialog(null, "Obrigado por utilizar o Hospital Geral do Estado", "Encerramento", JOptionPane.INFORMATION_MESSAGE);
    }

    private static PacienteInternado cadastrarPaciente() {
        try {

            String nome = JOptionPane.showInputDialog(null, "Digite o nome do paciente:");
            if (nome == null || nome.trim().isEmpty()) return null;

            String idadeStr = JOptionPane.showInputDialog(null, "Digite a idade de " + nome + ":");
            String leitoStr = JOptionPane.showInputDialog(null, "Digite o número do leito:");
            if (idadeStr == null || leitoStr == null) return null;

            int idade = Integer.parseInt(idadeStr);
            int leito = Integer.parseInt(leitoStr);


            PacienteInternado novoPaciente = new PacienteInternado(nome, idade, leito, 1);
            novoPaciente.adicionarHistorico("Paciente cadastrado no sistema. Leito " + leito);
            return novoPaciente;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Erro: Idade e Leito devem ser números inteiros.", "Erro de Entrada", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }


    private static void menuPacientesInternados(PacienteInternado paciente) {
        boolean noMenuInternado = true;

        while (noMenuInternado) {
            String menu = "Operações com: " + paciente.getNome() + " (Leito: " + paciente.getNumeroLeito() + ")\n"
                    + "--------------------------------------------------------\n"
                    + "1. Mostrar Informações Completas\n"
                    + "2. Adicionar Dias de Internação\n"
                    + "3. Adicionar Observação Diária ao Histórico\n"
                    + "4. Liberar Paciente \n"
                    + "0. Voltar ao Menu Principal\n\n"
                    + "Escolha uma opção:";

            String escolhaStr = JOptionPane.showInputDialog(null, menu, "Menu Paciente", JOptionPane.PLAIN_MESSAGE);

            if (escolhaStr == null) {
                noMenuInternado = false;
                continue;
            }

            int escolha = -1;
            try {
                escolha = Integer.parseInt(escolhaStr);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Opção inválida. Digite um número.", "Erro", JOptionPane.ERROR_MESSAGE);
                continue;
            }


            switch (escolha) {
                case 1:
                    paciente.mostrarInfo();
                    break;

                case 2:
                    try {
                        String diasAdd = JOptionPane.showInputDialog(null, "Quantos dias adicionar à internação?");
                        if (diasAdd != null) {
                            int dias = Integer.parseInt(diasAdd);
                            paciente.aumentarDias(dias);
                        }
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Valor inválido. Digite um número inteiro.", "Erro", JOptionPane.ERROR_MESSAGE);
                    }
                    break;

                case 3:
                    String registro = JOptionPane.showInputDialog(null, "Digite a observação:");
                    if (registro != null && !registro.trim().isEmpty()) {
                        paciente.adicionarHistorico("Observação: " + registro);
                        JOptionPane.showMessageDialog(null, "Registro adicionado ao histórico.", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                    }
                    break;

                case 4:
                    JOptionPane.showMessageDialog(null, paciente.getNome() + " liberado. ", "Liberação", JOptionPane.INFORMATION_MESSAGE);
                    noMenuInternado = false;
                    break;

                case 0:

                    noMenuInternado = false;
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opção não reconhecida. Tente novamente.", "Erro", JOptionPane.ERROR_MESSAGE);
                    break;
            }
        }
    }
}