package co.edu.cue.envios;

public class ServicioEnvios {

    private final RepositorioClientes clientes;
    private final CalculadoraTarifa calculadora;
    private final Notificador notificador;

    public ServicioEnvios(RepositorioClientes clientes, CalculadoraTarifa calculadora, Notificador notificador) {
        this.clientes = clientes;
        this.calculadora = calculadora;
        this.notificador = notificador;
    }

    public int registrarEnvio(String documento, double pesoKg, Zona zona, boolean express) {
        Cliente cliente = clientes.buscarPorDocumento(documento)
                .orElseThrow(() -> new ClienteNoEncontradoException(documento));

        int valor = calculadora.calcular(pesoKg, zona, express, cliente.enviosDelMes());

        clientes.registrarEnvio(documento);
        notificador.enviar(cliente.correo(), "Su envío fue registrado. Valor a pagar: $" + valor);
        return valor;
    }
}