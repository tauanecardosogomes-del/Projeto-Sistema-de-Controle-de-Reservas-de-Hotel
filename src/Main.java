import java.util.Scanner;

public  class Main {
    public static void main (String[] args){

        Scanner scanner = new Scanner(System.in);
        Reserva [] reservas =new Reserva[10];
        int quantidade = 0;
        int opcao;
        do {
            System.out.println("Sistema de Reservas");
            System.out.println();
            System.out.println("1- Nova reserva");
            System.out.println("2- Listar reservas");
            System.out.println("3- Buscar por nomes");
            System.out.println("4- Ordenar reservas por dia");
            System.out.println("5- Sair");
            System.out.println();
            System.out.println("Escolha uma opcao:");
            opcao = scanner.nextInt();
            switch (opcao){
                case 1:
                    if ( quantidade < 10){
                        System.out.println("Digite seu nome: ");
                        scanner.nextLine();
                        String nomeHospede = scanner.nextLine();
                        System.out.println("Digite o tipo de quarto: ");
                        String tipoQuarto = scanner.nextLine();

                        System.out.println("Digite o numero de dias: ");
                        int numeroDias = scanner.nextInt();
                        System.out.println("Digite o valor da diaria: ");
                        double valorDiaria = scanner.nextDouble();

                        reservas[quantidade] = new Reserva(
                                nomeHospede,
                                tipoQuarto,
                                numeroDias,
                                valorDiaria
                        );
                        quantidade++;
                        System.out.println("Reserva cadastrada!");
                    } else {
                        System.out.println("Limite de 10 reservas!");
                    } break;

                case 2:
                    if (quantidade ==0){
                        System.out.println("Nem uma reserva cadastrada");
                    } else {
                        for (int i = 0; i < quantidade; i++) {
                            System.out.println(reservas[i].toString());
                            System.out.println();
                        }
                    }break;

                case 3:
                    scanner.nextLine();
                    System.out.println("Digite o nome que deseja: ");
                    String nomeDesejado = scanner.nextLine();
                    boolean encontrou = false;
                    for ( int i = 0; i <quantidade; i ++){

                        if ( reservas[i].getNomeHospede().toLowerCase().contains(nomeDesejado.toLowerCase())){
                            System.out.println(reservas[i].toString());
                            encontrou = true;

                        }
                    }
                    if (!encontrou){
                        System.out.println("Nao há reservas com esse nome");
                    }
                    break;

                case 4:
                    if ( quantidade == 0){
                        System.out.println("Nenhuma reserva encontrada");
                    } else {
                        for (int i = 0; i < quantidade -1; i++){
                            for ( int j=0; j < quantidade -i - 1 ; j++ ){
                                if (reservas[j].getNumeroDias()< reservas[j + 1].getNumeroDias()){
                                    Reserva aux = reservas[j];
                                    reservas[j] = reservas[j + 1];
                                    reservas[j + 1] = aux;
                                    System.out.println();
                                }
                            }
                        }
                        System.out.println("Reservas ordenadas por número de dias:");
                        for (int i = 0; i< quantidade; i++){
                            System.out.println(reservas[i].toString());
                        }
                    }break;

                case 5:
                    System.out.println("Sistema encerrado");
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }
        } while (opcao != 5);
        scanner.close();

    }
}