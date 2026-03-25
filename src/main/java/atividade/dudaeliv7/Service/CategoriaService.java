package atividade.dudaeliv7.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import atividade.dudaeliv7.Model.CategoriaModel;
import atividade.dudaeliv7.Repository.CategoriaRepository;

import java.util.List;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository repository;

    public CategoriaModel criar(CategoriaModel categoria){
        return repository.save(categoria);
    }

    public List<CategoriaModel> listar(){
        return repository.findAll();
    }

    public CategoriaModel buscar(Long id){
        return repository.findById(id).orElse(null);
    }

    public void deletar(Long id){
        repository.deleteById(id);
    }
}