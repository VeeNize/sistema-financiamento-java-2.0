package modelo;

public class Casa extends Financiamento {

    private double areaConstruida;

    public Casa(double valorImovel,
                int prazoFinanciamento,
                double taxaJurosAnual,
                double areaConstruida) {

        super(valorImovel,
              prazoFinanciamento,
              taxaJurosAnual);

        this.areaConstruida = areaConstruida;
    }

    @Override
    public double calcularPagamentoMensal() {

        double pagamentoBase =
                super.calcularPagamentoMensal();

        double juros =
                pagamentoBase * 0.10;

        try {

            if (80 > juros / 2) {

                throw new AumentoMaiorDoQueJurosException(
                        "Acréscimo maior que metade dos juros."
                );
            }

        } catch (AumentoMaiorDoQueJurosException e) {

            System.out.println(
                    "Exceção capturada: "
                            + e.getMessage()
            );
        }

        return pagamentoBase + 80;
    }
}
