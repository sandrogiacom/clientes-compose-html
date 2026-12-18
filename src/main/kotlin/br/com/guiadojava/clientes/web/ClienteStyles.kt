package br.com.guiadojava.clientes.web

import org.jetbrains.compose.web.css.*

object ClienteStyles : StyleSheet() {
    val container by style {
        maxWidth(900.px)
        property("margin", "32px auto")
        padding(0.px, 16.px)
        fontFamily("system-ui", "-apple-system", "sans-serif")
        color(Color("#0f172a"))
    }

    val header by style {
        display(DisplayStyle.Flex)
        justifyContent(JustifyContent.SpaceBetween)
        alignItems(AlignItems.Center)
        marginBottom(24.px)
    }

    val table by style {
        width(100.percent)
        property("border-collapse", "collapse")
        marginTop(12.px)
    }

    val cell by style {
        padding(12.px)
        property("border-bottom", "1px solid #cbd5e1")
        textAlign("left")
    }

    val formGroup by style {
        display(DisplayStyle.Flex)
        flexDirection(FlexDirection.Column)
        gap(6.px)
        marginBottom(16.px)
    }

    val input by style {
        padding(8.px, 12.px)
        borderRadius(6.px)
        border(1.px, LineStyle.Solid, Color("#94a3b8"))
        fontSize(15.px)
    }

    val btnPrimary by style {
        backgroundColor(Color("#0f766e"))
        color(Color.white)
        padding(8.px, 16.px)
        borderRadius(6.px)
        border(0.px)
        textDecoration("none")
        cursor("pointer")
        fontSize(14.px)
    }

    val btnDanger by style {
        backgroundColor(Color("#be123c"))
        color(Color.white)
        padding(6.px, 12.px)
        borderRadius(6.px)
        border(0.px)
        cursor("pointer")
        fontSize(13.px)
    }

    val actions by style {
        display(DisplayStyle.Flex)
        gap(10.px)
        alignItems(AlignItems.Center)
    }
}
