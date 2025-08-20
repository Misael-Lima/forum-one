package com.alura.forum.controller;

import com.alura.forum.domain.dto.TopicoDTO;
import com.alura.forum.domain.dto.TopicoRespostaDto;
import com.alura.forum.domain.dto.AtualizacaoTopicoDTO;
import com.alura.forum.domain.model.Topico;
import com.alura.forum.domain.repository.CursoRepository;
import com.alura.forum.domain.repository.TopicoRepository;
import com.alura.forum.domain.repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CursoRepository cursoRepository;

    @PostMapping
    @Transactional
    public ResponseEntity<TopicoRespostaDto> cadastrar(@RequestBody @Valid TopicoDTO dados, UriComponentsBuilder uriBuilder) {
        var autor = usuarioRepository.getReferenceById(dados.autorId());
        var curso = cursoRepository.getReferenceById(dados.cursoId());
        
        var topico = new Topico();
        topico.setTitulo(dados.titulo());
        topico.setMensagem(dados.mensagem());
        topico.setAutor(autor);
        topico.setCurso(curso);
        
        topicoRepository.save(topico);
        
        var uri = uriBuilder.path("/topicos/{id}").buildAndExpand(topico.getId()).toUri();
        return ResponseEntity.created(uri).body(new TopicoRespostaDto(topico));
    }

    @GetMapping
    public ResponseEntity<List<TopicoRespostaDto>> listar() {
        var topicos = topicoRepository.findAll();
        return ResponseEntity.ok(topicos.stream().map(TopicoRespostaDto::new).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicoRespostaDto> detalhar(@PathVariable Long id) {
        var topico = topicoRepository.findById(id);
        
        if (topico.isPresent()) {
            return ResponseEntity.ok(new TopicoRespostaDto(topico.get()));
        }
        
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<TopicoRespostaDto> atualizar(@PathVariable Long id, @RequestBody @Valid AtualizacaoTopicoDTO dados) {
        var topico = topicoRepository.findById(id);
        
        if (topico.isPresent()) {
            var topicoAtualizado = topico.get();
            topicoAtualizado.setTitulo(dados.titulo());
            topicoAtualizado.setMensagem(dados.mensagem());
            
            return ResponseEntity.ok(new TopicoRespostaDto(topicoAtualizado));
        }
        
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<?> excluir(@PathVariable Long id) {
        var topico = topicoRepository.findById(id);
        
        if (topico.isPresent()) {
            topicoRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        
        return ResponseEntity.notFound().build();
    }
}
