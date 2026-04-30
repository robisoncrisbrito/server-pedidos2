package br.edu.utfpr.serverpedidos2.repository

import br.edu.utfpr.serverpedidos2.entity.Categoria
import org.springframework.data.jpa.repository.JpaRepository

interface CategoriaRepository : JpaRepository<Categoria, Int>