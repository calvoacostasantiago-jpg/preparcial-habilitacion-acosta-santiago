package co.edu.cue.envios;

import java.util.Optional;

public interface RepositorioClientes {

    Optional<Cliente> buscarPorDocumento(String documento);

    void registrarEnvio(String documento);
}