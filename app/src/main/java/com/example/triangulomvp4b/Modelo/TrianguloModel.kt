package com.example.triangulomvp4b.Modelo

import com.example.triangulomvp4b.Contrato.TrianguloContract
import kotlin.math.sqrt

class TrianguloModel: TrianguloContract.TrianguloModel{
    override fun calcularArea(
        lado1: Float,
        lado2: Float,
        lado3: Float
    ): Float {
        val s : Float = (lado1+lado2+lado3)/2
        val area:Float=(sqrt(s*(s-lado1)*(s-lado2)*(s-lado3)))
        return area
    }

    override fun calcularPerimetro(
        lado1: Float,
        lado2: Float,
        lado3: Float
    ): Float {
        return lado1+lado2+lado3
    }

    override fun calcularTipoTriangulo(
        lado1: Float,
        lado2: Float,
        lado3: Float
    ): String {
        if(lado1 == lado2 && lado2 == lado3)
            return "Equilatero"
        else if(lado1 != lado2 && lado3 != lado1)
            return "Escaleno"
        else
            return "Isoceles"
    }

    override fun validarTriangulo(
        lado1: Float,
        lado2: Float,
        lado3: Float
    ): Boolean {
        return (lado1+lado2 > lado3 && lado2+lado3 > lado1 && lado3+lado1 > lado2)
    }
}