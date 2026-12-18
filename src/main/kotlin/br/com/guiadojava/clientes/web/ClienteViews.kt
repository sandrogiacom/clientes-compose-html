@file:JvmName("ClientePages")

package br.com.guiadojava.clientes.web

import androidx.compose.runtime.Composable
import br.com.guiadojava.clientes.domain.Cliente
import org.jetbrains.compose.web.attributes.*
import org.jetbrains.compose.web.css.Style
import org.jetbrains.compose.web.dom.*
import org.springframework.experimental.compose.servlet.ComposeHtmlView
import org.springframework.experimental.compose.servlet.composeDocument

@Composable
fun AppLayout(titulo: String, conteudo: @Composable () -> Unit) {
    Html(attrs = { lang("pt-BR") }) {
        Head {
            Meta(attrs = { charset("UTF-8") })
            Title { Text(titulo) }
            Style(ClienteStyles)
        }
        Body {
            Main(attrs = { classes(ClienteStyles.container) }) {
                conteudo()
            }
        }
    }
}

@Composable
fun CampoFormulario(
    idCampo: String,
    rotulo: String,
    valorInicial: String,
    tipo: InputType<String> = InputType.Text
) {
    Div(attrs = { classes(ClienteStyles.formGroup) }) {
        Label(forId = idCampo) { Text(rotulo) }
        Input(type = tipo) {
            id(idCampo)
            name(idCampo)
            value(valorInicial)
            required()
            classes(ClienteStyles.input)
        }
    }
}

fun listaClientesView(clientes: List<Cliente>): ComposeHtmlView = composeDocument {
    AppLayout("Cadastro de Clientes") {
        Div(attrs = { classes(ClienteStyles.header) }) {
            H1 { Text("Clientes (${clientes.size})") }
            A(href = "/clientes/novo", attrs = { classes(ClienteStyles.btnPrimary) }) {
                Text("+ Novo Cliente")
            }
        }

        if (clientes.isEmpty()) {
            P { Text("Nenhum cliente cadastrado.") }
        } else {
            Table(attrs = { classes(ClienteStyles.table) }) {
                Thead {
                    Tr {
                        Th(attrs = { classes(ClienteStyles.cell) }) { Text("ID") }
                        Th(attrs = { classes(ClienteStyles.cell) }) { Text("Nome") }
                        Th(attrs = { classes(ClienteStyles.cell) }) { Text("E-mail") }
                        Th(attrs = { classes(ClienteStyles.cell) }) { Text("Telefone") }
                        Th(attrs = { classes(ClienteStyles.cell) }) { Text("Ações") }
                    }
                }
                Tbody {
                    clientes.forEach { cliente ->
                        Tr {
                            Td(attrs = { classes(ClienteStyles.cell) }) { Text("${cliente.id}") }
                            Td(attrs = { classes(ClienteStyles.cell) }) { Text(cliente.nome) }
                            Td(attrs = { classes(ClienteStyles.cell) }) { Text(cliente.email) }
                            Td(attrs = { classes(ClienteStyles.cell) }) { Text(cliente.telefone) }
                            Td(attrs = { classes(ClienteStyles.cell) }) {
                                Div(attrs = { classes(ClienteStyles.actions) }) {
                                    A(href = "/clientes/${cliente.id}/editar") { Text("Editar") }
                                    Form(
                                        action = "/clientes/${cliente.id}/excluir",
                                        attrs = { method(FormMethod.Post) }
                                    ) {
                                        Button(attrs = {
                                            type(ButtonType.Submit)
                                            classes(ClienteStyles.btnDanger)
                                        }) {
                                            Text("Excluir")
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

fun formularioClienteView(cliente: Cliente? = null): ComposeHtmlView = composeDocument {
    val ehEdicao = cliente?.id != null
    val titulo = if (ehEdicao) "Editar Cliente #${cliente?.id}" else "Novo Cliente"

    AppLayout(titulo) {
        H1 { Text(titulo) }

        Form(action = "/clientes/salvar", attrs = { method(FormMethod.Post) }) {
            if (ehEdicao) {
                Input(type = InputType.Hidden) {
                    name(Cliente::id.name)
                    value("${cliente?.id}")
                }
            }

            CampoFormulario(
                idCampo = Cliente::nome.name,
                rotulo = "Nome completo",
                valorInicial = cliente?.nome.orEmpty()
            )
            CampoFormulario(
                idCampo = Cliente::email.name,
                rotulo = "E-mail",
                valorInicial = cliente?.email.orEmpty(),
                tipo = InputType.Email
            )
            CampoFormulario(
                idCampo = Cliente::telefone.name,
                rotulo = "Telefone",
                valorInicial = cliente?.telefone.orEmpty(),
                tipo = InputType.Tel
            )

            Div(attrs = { classes(ClienteStyles.actions) }) {
                Button(attrs = {
                    type(ButtonType.Submit)
                    classes(ClienteStyles.btnPrimary)
                }) {
                    Text("Salvar")
                }
                A(href = "/clientes") { Text("Cancelar") }
            }
        }
    }
}
