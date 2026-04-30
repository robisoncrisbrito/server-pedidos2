package br.edu.utfpr.serverpedidos2.entity

import jakarta.persistence.Entity
import jakarta.persistence.Id

@Entity
class Categoria {
    @Id
    var id: Int = 0
    var nome: String = ""
}

