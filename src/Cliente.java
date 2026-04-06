public class Cliente {
    String nomeCompleto;
    String nomeMaiusculo;
    int mesa;

    Cliente (String nomeCompleto, int mesa) {

        this.nomeCompleto = nomeCompleto;
        this.mesa = mesa;
    }
    String getPrimeiroNome() {
        return nomeCompleto.split(" ")[0];

    }
    String nomeMaiusculo() {
        return nomeCompleto.toUpperCase();
    }

}
