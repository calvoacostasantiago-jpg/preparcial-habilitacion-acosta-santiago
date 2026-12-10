package co.edu.cue.envios;

public class ClienteNoEncontradoException extends RuntimeException {

    public ClienteNoEncontradoException(String documento) {
        super("No existe un cliente con documento " + documento);
    }
}