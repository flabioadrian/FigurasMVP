package com.example.triangulomvp4b.Modelo

import com.example.triangulomvp4b.Contrato.RectanguloContract

class RectanguloModel : RectanguloContract.RectanguloModel {
    override fun calcularArea(lado1: Float, lado2: Float): Float {
        return lado1*lado2
    }

    override fun calcularPerimetro(lado1: Float, lado2: Float): Float {
        return lado1*2+lado2*2
    }

    override fun calcularEsCuadrado(lado1: Float, lado2: Float): String {
        return if(lado1 == lado2) "Cuadrado" else "Rectangulo"
    }

    override fun validarCuadrado(lado1: Float, lado2: Float): Boolean {
        return lado1 > 0 && lado2 > 0
    }
}