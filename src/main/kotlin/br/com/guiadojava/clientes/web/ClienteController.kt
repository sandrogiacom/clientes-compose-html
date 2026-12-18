package br.com.guiadojava.clientes.web

import br.com.guiadojava.clientes.domain.Cliente
import br.com.guiadojava.clientes.domain.ClienteRepository
import org.springframework.experimental.compose.servlet.ComposeHtmlView
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.*

@Controller
@RequestMapping("/clientes")
class ClienteController(
    private val repository: ClienteRepository
) {

    @GetMapping
    fun listar(): ComposeHtmlView {
        return listaClientesView(repository.listarTodos())
    }

    @GetMapping("/novo")
    fun novoFormulario(): ComposeHtmlView {
        return formularioClienteView()
    }

    @GetMapping("/{id}/editar")
    fun editarFormulario(@PathVariable id: Long): ComposeHtmlView {
        val cliente = repository.buscarPorId(id)
            ?: throw IllegalArgumentException("Cliente não encontrado: $id")
        return formularioClienteView(cliente)
    }

    @PostMapping("/salvar")
    fun salvar(
        @RequestParam(required = false) id: Long?,
        @RequestParam nome: String,
        @RequestParam email: String,
        @RequestParam telefone: String
    ): String {
        repository.salvar(
            Cliente(
                id = id,
                nome = nome.trim(),
                email = email.trim(),
                telefone = telefone.trim()
            )
        )
        return "redirect:/clientes"
    }

    @PostMapping("/{id}/excluir")
    fun excluir(@PathVariable id: Long): String {
        repository.excluir(id)
        return "redirect:/clientes"
    }
}
