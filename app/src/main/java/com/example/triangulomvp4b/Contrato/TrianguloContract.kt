package com.example.triangulomvp4b.Contrato

interface TrianguloContract {
    interface TrianguloVista{
        fun showArea(area: Float)
        fun showPerimetro(perimetro: Float)
        fun showTipoTriangulo(tipo: String)
        fun showError()
    }
    interface TrianguloModel{
        fun calcularArea(lado1 : Float, lado2 : Float, lado3 : Float): Float
        fun calcularPerimetro(lado1 : Float, lado2 : Float, lado3 : Float): Float
        fun calcularTipoTriangulo(lado1 : Float, lado2 : Float, lado3 : Float): String
        fun validarTriangulo(lado1 : Float, lado2 : Float, lado3 : Float): Boolean
    }
    interface TrianguloPresentar{
        fun calcularArea(lado1 : Float, lado2 : Float, lado3 : Float)
        fun calcularPerimetro(lado1 : Float, lado2 : Float, lado3 : Float)
        fun calcularTipoTriangulo(lado1 : Float, lado2 : Float, lado3 : Float)
    }
}