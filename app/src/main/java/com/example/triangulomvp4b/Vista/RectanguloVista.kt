package com.example.triangulomvp4b.Vista

import com.example.triangulomvp4b.Contrato.RectanguloContract
import com.example.triangulomvp4b.Presentador.RectanguloPresentador

class RectanguloVista : RectanguloContract.RectanguloVista {

    private lateinit var presentar: RectanguloContract.RectanguloPresentar

    fun setPresentar(presentador: RectanguloPresentador){
        this.presentar = presentador
    }

    fun inicio(){
        println("Calculadora de rectangulo")
        println("Ingresa el lado 1")
        val lado1 = readln().toFloat()
        println("Ingresa el lado 2")
        val lado2 = readln().toFloat()

        println("Menu de opciones")
        println("[1] Calcular area:")
        println("[2] Calcular perimetro:")
        println("[3] Verificar tipo de figura:")
        println("[4] salir")
        val op : String =readln().toString()

        when(op){
            "1"->presentar.calcularArea(lado1,lado2)
            "2"->presentar.calcularPerimetro(lado1,lado2)
            "3"->presentar.calcularEsCuadrado(lado1,lado2)
            "4"->return
        }
    }

    override fun showArea(area: Float) {
        println("Area del Rectangulo es: ${area} M^2")
    }

    override fun showPerimetro(perimetro: Float) {
        println("Perimetro del Rectangulo es: ${perimetro}")
    }

    override fun showEsCuadrado(tipo: String) {
        println("La figura es un: ${tipo}")
    }

    override fun showError() {
        println("La figura no puede tener lado negativos")
    }
}