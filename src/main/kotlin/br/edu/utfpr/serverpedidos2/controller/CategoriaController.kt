package br.edu.utfpr.serverpedidos2.controller

import br.edu.utfpr.serverpedidos2.entity.Categoria
import br.edu.utfpr.serverpedidos2.repository.CategoriaRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import kotlin.jvm.optionals.getOrNull

@RestController
@RequestMapping("/categorias")
class CategoriaController(private val categoriaRepository: CategoriaRepository) {

    @GetMapping
    fun list(): List<Categoria> {
        return categoriaRepository.findAll()
    }

    @GetMapping("/{id}")
    fun findById(@PathVariable id: Int): ResponseEntity<Categoria> {

        val categoria = categoriaRepository.findById(id).getOrNull()

        if ( categoria != null ) {
            return ResponseEntity.ok(categoria)
        } else {
            return ResponseEntity.notFound().build()
        }

    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Int): ResponseEntity<Unit> {

        categoriaRepository.findById(id).getOrNull()?.let {
            categoriaRepository.delete(it)
        }

        return ResponseEntity.noContent().build()
    }

    @PostMapping
    fun save(@RequestBody entity: Categoria): Categoria {
        return categoriaRepository.save(entity)
    }

    /*
    INSERT INTO CATEGORIA VALUES (1, 'CATEGORIA 1');
    INSERT INTO CATEGORIA VALUES (2, 'CATEGORIA 2');
    INSERT INTO CATEGORIA VALUES (3, 'CATEGORIA 3');
    */

}