package com.example.triangulomvp4b.Vista

import com.example.triangulomvp4b.Contrato.TrianguloContract
import com.example.triangulomvp4b.Presentador.TrianguloPresentador
import com.example.triangulomvp4b.Modelo.TrianguloModel

class TrianguloVista: TrianguloContract.TrianguloVista {

    private lateinit var presentar: TrianguloContract.TrianguloPresentar

    fun setPresentar(presentador: TrianguloPresentador){
        this.presentar = presentador
    }

    fun inicio(){
        println("Calculadora de triangulo")
        println("Ingresa el lado 1")
        val lado1 = readln().toFloat()
        println("Ingresa el lado 2")
        val lado2 = readln().toFloat()
        println("Ingresa el lado 3")
        val lado3 = readln().toFloat()

        println("Menu de opciones")
        println("[1] Calcular area:")
        println("[2] Calcular perimetro:")
        println("[3] Calcular tipo de triangulo:")
        println("[4] salir")
        val op : String =readln().toString()

        when(op){
            "1"->presentar.calcularArea(lado1,lado2,lado3)
            "2"->presentar.calcularPerimetro(lado1,lado2,lado3)
            "3"->presentar.calcularTipoTriangulo(lado1,lado2,lado3)
            "4"->return
        }
    }

    override fun showArea(area: Float) {
        println("Area del triangulo es: ${area} M^2")
    }

    override fun showPerimetro(perimetro: Float) {
        println("Perimetro del triangulo es: ${perimetro}")
    }

    override fun showTipoTriangulo(tipo: String) {
        println("El tipo de triangulo es: ${tipo}")
    }

    override fun showError() {
        println("Los lados dados no forman un triangulo")
    }
}