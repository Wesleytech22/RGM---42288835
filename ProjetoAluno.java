import java.util.Scanner;

public class ProjetoAluno {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Aluno aluno = new Aluno();
        int opcao;
        
        System.out.println("=== SISTEMA DE CADASTRO DE ALUNOS ===\n");
        
        do {
            System.out.println("===== MENU PRINCIPAL =====");
            System.out.println("1 - Cadastrar dados do aluno");
            System.out.println("2 - Alterar dados do aluno");
            System.out.println("3 - Listar dados do aluno");
            System.out.println("9 - Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = scanner.nextInt();
            scanner.nextLine();
            
            System.out.println();
            
            switch (opcao) {
                case 1:
                    System.out.println("=== CADASTRO DE ALUNO ===");
                    
                    System.out.print("Digite o RGM: ");
                    int rgm = scanner.nextInt();
                    scanner.nextLine();
                    
                    System.out.print("Digite o nome: ");
                    String nome = scanner.nextLine();
                    
                    System.out.print("Digite a mensalidade: R$ ");
                    float mensalidade = scanner.nextFloat();
                    
                    System.out.print("Digite o ano de nascimento: ");
                    int anoNascimento = scanner.nextInt();
                    
                    aluno.setRgm(rgm);
                    aluno.setNome(nome);
                    aluno.setMensalidade(mensalidade);
                    aluno.setAnoNascimento(anoNascimento);
                    
                    System.out.println("\n Aluno cadastrado com sucesso!\n");
                    break;
                    
                case 2:
                    if (verificarCadastro(aluno)) {
                        System.out.println("=== ALTERAÇÃO DE DADOS ===");
                        System.out.println("Deixe em branco para manter o valor atual\n");
                        
                        System.out.print("Novo RGM (" + aluno.getRgm() + "): ");
                        String novoRgm = scanner.nextLine();
                        if (!novoRgm.isEmpty()) {
                            aluno.setRgm(Integer.parseInt(novoRgm));
                        }
                      
                        System.out.print("Novo nome (" + aluno.getNome() + "): ");
                        String novoNome = scanner.nextLine();
                        if (!novoNome.isEmpty()) {
                            aluno.setNome(novoNome);
                        }
                        
                        System.out.print("Nova mensalidade (R$ " + String.format("%.2f", aluno.getMensalidade()) + "): ");
                        String novaMensalidade = scanner.nextLine();
                        if (!novaMensalidade.isEmpty()) {
                            aluno.setMensalidade(Float.parseFloat(novaMensalidade));
                        }
                        
                       
                        System.out.print("Novo ano de nascimento (" + aluno.getAnoNascimento() + "): ");
                        String novoAno = scanner.nextLine();
                        if (!novoAno.isEmpty()) {
                            aluno.setAnoNascimento(Integer.parseInt(novoAno));
                        }
                        
                        System.out.println("\n Dados alterados com sucesso!\n");
                    } else {
                        System.out.println(" Nenhum aluno cadastrado. Cadastre um aluno primeiro!\n");
                    }
                    break;
                    
                case 3:
                    if (verificarCadastro(aluno)) {
                        aluno.exibirDados();
                    } else {
                        System.out.println("Nenhum aluno cadastrado. Cadastre um aluno primeiro!\n");
                    }
                    break;
                    
                case 9:
                    System.out.println(" Saindo do sistema...");
                    System.out.println("Obrigado por utilizar o sistema de cadastro de alunos!");
                    break;
                    
                default:
                    System.out.println(" Opção inválida! Digite uma opção entre 1, 2, 3 ou 9.\n");
                    break;
            }
            
        } while (opcao != 9);
        
        scanner.close();
    }
    
    private static boolean verificarCadastro(Aluno aluno) {
        return aluno.getRgm() != 0 || !aluno.getNome().isEmpty();
    }
}