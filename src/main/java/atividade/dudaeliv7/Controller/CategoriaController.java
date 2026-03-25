package atividade.dudaeliv7.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import atividade.dudaeliv7.Model.CategoriaModel;
import atividade.dudaeliv7.Service.CategoriaService;

import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @PostMapping
    public CategoriaModel criar(@RequestBody CategoriaModel categoria){
        return categoriaService.criar(categoria);
    }

    @GetMapping
    public List<CategoriaModel> listar(){
        return categoriaService.listar();
    }

    @GetMapping("/{id}")
    public CategoriaModel buscar(@PathVariable Long id){
        return categoriaService.buscar(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        categoriaService.deletar(id);
    }
}