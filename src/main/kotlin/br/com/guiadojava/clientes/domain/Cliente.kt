package br.com.guiadojava.clientes.domain

import org.springframework.stereotype.Repository
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicLong

data class Cliente(
    val id: Long? = null,
    val nome: String,
    val email: String,
    val telefone: String
)

@Repository
class ClienteRepository {
    private val sequence = AtomicLong(0)
    private val storage = ConcurrentHashMap<Long, Cliente>()

    init {
        salvar(Cliente(nome = "Ana Beatriz Souza", email = "ana.souza@exemplo.com.br", telefone = "(11) 98877-1122"))
        salvar(Cliente(nome = "Carlos Eduardo Lima", email = "carlos.lima@exemplo.com.br", telefone = "(47) 99123-4567"))
    }

    fun listarTodos(): List<Cliente> = storage.values.sortedBy { it.id }

    fun buscarPorId(id: Long): Cliente? = storage[id]

    fun salvar(cliente: Cliente): Cliente {
        val idAtual = cliente.id ?: sequence.incrementAndGet()
        val registro = cliente.copy(id = idAtual)
        storage[idAtual] = registro
        return registro
    }

    fun excluir(id: Long) {
        storage.remove(id)
    }
}
