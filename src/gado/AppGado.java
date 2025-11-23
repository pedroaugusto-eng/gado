package gado;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AppGado {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Res> cabecaGado = new ArrayList<Res>();
        int opc = 0;
        int codigo;
        int leite;
        int alim;
        int mesNasc;
        int anoNasc;
        boolean abate;

        System.out.println("Bem-vindo ao gerenciamento de cabeças de gado!");

        do {
            System.out.println("\n1 - Inserir uma nova cabeça de gado");
            System.out.println("2 - Alterar a quantidade total de leite produzida por semana na fazenda.");
            System.out.println("3 - Alterar a quantidade total de alimento consumido por semana na fazenda.");
            System.out.println("4 - Abate.");
            System.out.println("5 - Listar cabeças de gado.");
            System.out.println("0 - Sair");
            System.out.print("Selecione uma opção: ");
            opc = sc.nextInt();
            try {
                switch (opc) {
                    case 1:
                        System.out.print("\nInsira o código da cabeça de gado: ");
                        codigo = sc.nextInt();
                        System.out.print("Insira a quantidade total de leite produzida por semana na fazenda: ");
                        leite = sc.nextInt();
                        System.out.print("Insira a quantidade total de alimento consumido por semana na fazenda: ");
                        alim = sc.nextInt();
                        System.out.print("Insira o mês de nascimento: ");
                        mesNasc = sc.nextInt();
                        System.out.print("Insira o ano de nascimento: ");
                        anoNasc = sc.nextInt();
                        Res g = new Res(codigo, leite, alim, mesNasc, anoNasc);
                        cabecaGado.add(g);
                        break;

                    case 2:
                        System.out.print("\nInforme a nova quantidade de leite prosuzido por semana: ");
                        leite = sc.nextInt();
                        System.out.print("Informe o código da cabeça de gado que deseja fazer a alteração: ");
                        codigo = sc.nextInt();
                        for (Res gado : cabecaGado) {
                            if (gado.getCodigo() == codigo) {
                                gado.setLeite(leite);
                            }
                        }
                        break;

                    case 3:
                        System.out.print("\nInforme a nova quantidade de alimento consumido por semana: ");
                        alim = sc.nextInt();
                        System.out.print("Informe o código da cabeça de gado que deseja fazer a alteração: ");
                        codigo = sc.nextInt();
                        for (Res gado : cabecaGado) {
                            if (gado.getCodigo() == codigo) {
                                gado.setAlim(alim);
                            }
                        }
                        break;

                    case 4:
                        System.out.print("\nInforme o código da cabeça de gado que irá para o abate: ");
                        codigo = sc.nextInt();
                        for (Res gado : cabecaGado) {
                            if (gado.getCodigo() == codigo) {
                                gado.preencheAbate();

                                if (gado.getAbate()) {
                                    cabecaGado.remove(gado);
                                    System.out.println("Abate realizado com sucesso!");
                                } else {
                                    System.out.println("Cabeça de gado não está nos critérios de abate!");
                                }

                            } else {
                                System.out.println("Código não encrontrado!");
                            }

                        }
                        break;

                    case 5:
                        System.out.println(cabecaGado);
                        break;

                    case 0:
                        System.out.println("Encerrando a aplicação...");
                        break;

                    default:
                        System.out.println("Opção inválida! Tente novamente.");
                        break;
                }
            } catch (Exception e) {
                System.out.println("Erro! Digite um número válido.");
            }

        } while (opc != 0);
    }
}
