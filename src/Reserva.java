public class Reserva {

    private String nomeHospede;
    private String tipoQuarto;
    private int numeroDias;
    private double valorDiaria;

    public Reserva(String nomeHospede, String tipoQuarto, int numeroDias, double valorDiaria) {
        this.nomeHospede = nomeHospede;
        this.tipoQuarto = tipoQuarto;
        setNumeroDias(numeroDias);
        setValorDiaria(valorDiaria);
    }

    public String getNomeHospede() {
        return nomeHospede;
    }

    public void setNomeHospede(String nomeHospede) {
        this.nomeHospede = nomeHospede;
    }

    public String getTipoQuarto() {
        return tipoQuarto;
    }

    public void setTipoQuarto(String tipoQuarto) {
        this.tipoQuarto = tipoQuarto;
    }

    public int getNumeroDias() {
        return numeroDias;
    }

    public void setNumeroDias(int numeroDias) {
        if (numeroDias >= 1) {
            this.numeroDias = numeroDias;
        } else {
            System.out.println("Número de dias inválido");
        }
    }

    public double getValorDiaria() {
        return valorDiaria;
    }

    public void setValorDiaria(double valorDiaria) {
        if (valorDiaria > 0) {
            this.valorDiaria = valorDiaria;
        } else {
            System.out.println("Valor da diária inválido");
        }
    }

    public double calcularValorTotal() {
        return valorDiaria * numeroDias;

    }
    @Override
    public String toString() {
        return "Hospede: " + nomeHospede +
                "\nQuarto: " + tipoQuarto +
                "\nDias: " + numeroDias +
                "\nDiaria: " + valorDiaria +
                "\nTotal: " + calcularValorTotal();
    }
}

