package com.example.triangulomvp4b.Contrato

interface RectanguloContract {
    interface RectanguloVista{
        fun showArea(area: Float)
        fun showPerimetro(perimetro: Float)
        fun showEsCuadrado(tipo: String)
        fun showError()
    }
    interface RectanguloModel{
        fun calcularArea(lado1 : Float, lado2 : Float): Float
        fun calcularPerimetro(lado1 : Float, lado2 : Float): Float
        fun calcularEsCuadrado(lado1 : Float, lado2 : Float): String

        fun validarCuadrado(lado1: Float, lado2: Float) : Boolean
    }
    interface RectanguloPresentar{
        fun calcularArea(lado1 : Float, lado2 : Float)
        fun calcularPerimetro(lado1 : Float, lado2 : Float)
        fun calcularEsCuadrado(lado1 : Float, lado2 : Float)
    }
}