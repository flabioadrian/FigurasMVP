package com.example.triangulomvp4b

import com.example.triangulomvp4b.Presentador.RectanguloPresentador
import com.example.triangulomvp4b.Vista.RectanguloVista

fun main(){
    var objeto = RectanguloVista()
    var presentador = RectanguloPresentador(objeto)
    objeto.setPresentar(presentador)
    objeto.inicio()
}