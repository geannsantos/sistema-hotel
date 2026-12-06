import java.util.ArrayList;

public class Hotel {

    ArrayList<Quarto> quartos = new ArrayList<>();

    public void adicionarQuarto(Quarto quarto){
        quartos.add(quarto);
    }

    public void listarQuarto(){
        System.out.println("==========================");
        System.out.println("     Lista de Quartos");
        System.out.println("==========================");

        for (int i = 0; i < quartos.size(); i++){
            System.out.println("Número: " + quartos.get(i).getNumero());
            System.out.println("Tipo: " + quartos.get(i).getTipo());

            if (quartos.get(i).isDisponibilidade()){
                System.out.println("Disponibilidade: disponivel");
            } else {
                System.out.println("Disponibilidade: indisponivel");
            }
            System.out.println();
        }
    }

    public void reservarQuarto(int numeroQuarto){

        for (int i = 0; i < quartos.size(); i++){
            if (quartos.get(i).getNumero() == numeroQuarto){
                if (quartos.get(i).isDisponibilidade()){

                    quartos.get(i).setDisponibilidade(false);
                    System.out.println("Quarto reservado");
                } else {
                    System.out.println("Quarto indisponivel");
                }
                return;
            }

        }
        System.out.println("Quarto nao encontrado");
    }

    public void cancelarReserva (int numeroQuarto) {

        for (int i = 0; i < quartos.size(); i++) {
            if (quartos.get(i).getNumero() == numeroQuarto) {

                if (quartos.get(i).isDisponibilidade()){
                    System.out.println("Quarto nao estava reservado");
                } else {
                    quartos.get(i).setDisponibilidade(true);
                    System.out.println("Reserva cancelada");
                }
                return;
            }
        }
        System.out.println("Quarto nao encontrado");
    }
}
