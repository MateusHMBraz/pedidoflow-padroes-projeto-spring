package com.pedidoflow.service;

import com.pedidoflow.client.ViaCepClient;
import com.pedidoflow.dto.ClienteRequest;
import com.pedidoflow.exception.CepInvalidoException;
import com.pedidoflow.exception.RecursoNaoEncontradoException;
import com.pedidoflow.model.Cliente;
import com.pedidoflow.model.Endereco;
import com.pedidoflow.repository.ClienteRepository;
import com.pedidoflow.repository.EnderecoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final EnderecoRepository enderecoRepository;
    private final ViaCepClient viaCepClient;

    public ClienteService(ClienteRepository clienteRepository,
                          EnderecoRepository enderecoRepository,
                          ViaCepClient viaCepClient) {
        this.clienteRepository = clienteRepository;
        this.enderecoRepository = enderecoRepository;
        this.viaCepClient = viaCepClient;
    }

    public Cliente cadastrar(ClienteRequest request) {
        Endereco endereco = obterEndereco(request.cep());
        return clienteRepository.save(new Cliente(request.nome(), request.email(), endereco));
    }

    public Cliente buscarPorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Cliente " + id + " nao encontrado"));
    }

    public List<Cliente> listar() {
        return clienteRepository.findAll();
    }

    /** Procura o CEP no banco; se nao achar, consulta a ViaCEP e salva para as proximas vezes. */
    private Endereco obterEndereco(String cepInformado) {
        String digitos = cepInformado.replace("-", "");
        String cepFormatado = digitos.substring(0, 5) + "-" + digitos.substring(5);

        return enderecoRepository.findById(cepFormatado).orElseGet(() -> {
            Endereco encontrado = viaCepClient.consultarCep(digitos);
            if (encontrado == null || encontrado.getCep() == null) {
                throw new CepInvalidoException(cepFormatado);
            }
            return enderecoRepository.save(encontrado);
        });
    }
}
