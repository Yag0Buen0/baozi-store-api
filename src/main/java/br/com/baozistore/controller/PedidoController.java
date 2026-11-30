package br.com.baozistore.controller;

import br.com.baozistore.model.Pedido;
import br.com.baozistore.repository.ClienteRepository;
import br.com.baozistore.repository.PedidoRepository;
import br.com.baozistore.repository.ProdutoRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {
    private final PedidoRepository pedidos;
    private final ClienteRepository clientes;
    private final ProdutoRepository produtos;

    public PedidoController(PedidoRepository pedidos, ClienteRepository clientes, ProdutoRepository produtos) {
        this.pedidos = pedidos;
        this.clientes = clientes;
        this.produtos = produtos;
    }

    private void validarRelacionamentos(Pedido pedido) {
        if (!clientes.existsById(pedido.getClienteId()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cliente informado não existe");
        if (!produtos.existsById(pedido.getProdutoId()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Produto informado não existe");
        if (pedido.getQuantidade() == null || pedido.getQuantidade() < 1)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A quantidade deve ser maior que zero");
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Pedido criar(@Valid @RequestBody Pedido pedido) {
        pedido.setId(null);
        validarRelacionamentos(pedido);
        return pedidos.save(pedido);
    }

    @GetMapping
    public List<Pedido> listar() { return pedidos.findAll(); }

    @GetMapping("/{id}")
    public Pedido buscar(@PathVariable Long id) {
        return pedidos.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido não encontrado"));
    }

    @PutMapping("/{id}")
    public Pedido atualizar(@PathVariable Long id, @Valid @RequestBody Pedido dados) {
        Pedido atual = buscar(id);
        validarRelacionamentos(dados);
        atual.setClienteId(dados.getClienteId());
        atual.setProdutoId(dados.getProdutoId());
        atual.setQuantidade(dados.getQuantidade());
        return pedidos.save(atual);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        if (!pedidos.existsById(id))
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido não encontrado");
        pedidos.deleteById(id);
    }
}
