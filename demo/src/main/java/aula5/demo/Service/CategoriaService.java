package aula5.demo.service;

import aula5.demo.dto.CategoriaRequest;
import aula5.demo.dto.CategoriaResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoriaService {

    private final List<CategoriaResponse> categorias = new ArrayList<>();
    private Long nextId = 1L;

    public CategoriaService() {
        categorias.add(new CategoriaResponse(nextId++, "Eletrônicos", "Dispositivos eletrônicos"));
        categorias.add(new CategoriaResponse(nextId++, "Periféricos", "Acessórios de computador"));
    }

    public List<CategoriaResponse> listarTodas() {
        return categorias;
    }

    public CategoriaResponse buscarPorId(Long id) {
        return categorias.stream()
                .filter(c -> c.id().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));
    }

    public CategoriaResponse criar(CategoriaRequest request) {
        CategoriaResponse nova = new CategoriaResponse(
                nextId++,
                request.nome(),
                request.descricao()
        );
        categorias.add(nova);
        return nova;
    }
}