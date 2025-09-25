package com.example.triangulomvp4b.Presentador

import com.example.triangulomvp4b.Contrato.RectanguloContract
import com.example.triangulomvp4b.Modelo.RectanguloModel

class RectanguloPresentador(private val vista: RectanguloContract.RectanguloVista) : RectanguloContract.RectanguloPresentar {

    private val modelo : RectanguloContract.RectanguloModel = RectanguloModel()

    override fun calcularArea(lado1: Float, lado2: Float) {
        if(modelo.validarCuadrado(lado1,lado2)) {
            val area = modelo.calcularArea(lado1, lado2)
            vista.showArea(area)
        }
        else{
            vista.showError()
        }
    }

    override fun calcularPerimetro(lado1: Float, lado2: Float) {
        if(modelo.validarCuadrado(lado1,lado2)) {
            val perimetro = modelo.calcularPerimetro(lado1, lado2)
            vista.showPerimetro(perimetro)
        }
        else{
            vista.showError()
        }
    }

    override fun calcularEsCuadrado(lado1: Float, lado2: Float) {
        if(modelo.validarCuadrado(lado1,lado2)) {
            val tipo = modelo.calcularEsCuadrado(lado1, lado2)
            vista.showEsCuadrado(tipo)
        }
        else{
            vista.showError()
        }
    }
}