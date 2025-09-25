package com.example.triangulomvp4b.Presentador

import com.example.triangulomvp4b.Contrato.TrianguloContract
import com.example.triangulomvp4b.Modelo.TrianguloModel

class TrianguloPresentador(private val vista: TrianguloContract.TrianguloVista): TrianguloContract.TrianguloPresentar {

    private val modelo : TrianguloContract.TrianguloModel = TrianguloModel()

    override fun calcularArea(lado1: Float, lado2: Float, lado3: Float) {
        if(modelo.validarTriangulo(lado1,lado2,lado3)) {
            val area = modelo.calcularArea(lado1, lado2, lado3)
            vista.showArea(area)
        }
        else{
            vista.showError()
        }

    }

    override fun calcularPerimetro(lado1: Float, lado2: Float, lado3: Float) {
        if(modelo.validarTriangulo(lado1,lado2,lado3)) {
            val perimetro = modelo.calcularPerimetro(lado1, lado2, lado3)
            vista.showPerimetro(perimetro)
        }
        else{
            vista.showError()
        }
    }

    override fun calcularTipoTriangulo(
        lado1: Float,
        lado2: Float,
        lado3: Float
    ) {
        if(modelo.validarTriangulo(lado1,lado2,lado3)) {
            val tipo = modelo.calcularTipoTriangulo(lado1, lado2, lado3)
            vista.showTipoTriangulo(tipo)
        }
        else{
            vista.showError()
        }
    }
}