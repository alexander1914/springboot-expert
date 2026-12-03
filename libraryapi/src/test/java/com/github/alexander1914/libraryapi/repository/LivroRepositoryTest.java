package com.github.alexander1914.libraryapi.repository;

import com.github.alexander1914.libraryapi.model.Autor;
import com.github.alexander1914.libraryapi.model.GeneroLivro;
import com.github.alexander1914.libraryapi.model.Livro;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@SpringBootTest
class LivroRepositoryTest {

    @Autowired
    LivroRepository livroRepository;

    @Autowired
    AutorRepository autorRepository;

    @Test
    void salvarLivroTest() {
        Livro livro = new Livro();
        livro.setIsbn("90887-84874");
        livro.setPreco(BigDecimal.valueOf(100));
        livro.setGenero(GeneroLivro.FICCAO);
        livro.setTitulo("UFO");
        livro.setDataPublicacao(LocalDate.of(1980, 1, 2));

        Autor autor = autorRepository
                .findById(UUID.fromString("5006fabb-3f67-4262-b69a-80c311261517"))
                .orElse(null);

        livro.setAutor(autor);

        livroRepository.save(livro);
    }

    @Test
    void salvarCascadeLivroTest() {
        Livro livro = new Livro();
        livro.setIsbn("90887-84874");
        livro.setPreco(BigDecimal.valueOf(100));
        livro.setGenero(GeneroLivro.BIOGRAFIA);
        livro.setTitulo("Outro Livro");
        livro.setDataPublicacao(LocalDate.of(1980, 1, 2));

        Autor autor = new Autor();
        autor.setNome("Nathalia");
        autor.setNacionalidade("Brasileira");
        autor.setDataNascimento(LocalDate.of(1997, 12, 22));

        /// Implemented a way cascade
        livro.setAutor(autor);

        livroRepository.save(livro);
    }

    @Test
    void atualizarAutorDoLivro() {
        UUID id = UUID.fromString("d18277bc-d6b1-4cdb-a988-d28bfd662de0");
        var livroParaAtualizar = livroRepository.findById(id).orElse(null);

        UUID idAutor = UUID.fromString("a5df7ee4-f248-4c65-8580-6c813a3d65e8");
        Autor autor = autorRepository.findById(idAutor).orElse(null);

        livroParaAtualizar.setAutor(autor);

        livroRepository.save(livroParaAtualizar);
    }

    @Test
    void deletarLivroPorId() {
        UUID id = UUID.fromString("d18277bc-d6b1-4cdb-a988-d28bfd662de0");
        livroRepository.deleteById(id);
    }

    @Test
    void deletarLivroPorCascade() {
        UUID id = UUID.fromString("d18277bc-d6b1-4cdb-a988-d28bfd662de0");
        livroRepository.deleteById(id);
    }

    @Test
    @Transactional
    void buscarLivroTest() {
        UUID id = UUID.fromString("d18277bc-d6b1-4cdb-a988-d28bfd662de0");
        Livro livro = livroRepository.findById(id).orElse(null);
        System.out.println("Livro: ");
        System.out.println(livro.getTitulo());

        System.out.println("Autor: ");
        System.out.println(livro.getAutor().getNome());
    }

    @Test
    void buscarPorTituloTest() {
        List<Livro> listaTitulos = livroRepository.findByTitulo("Abel Ferreira");
        listaTitulos.forEach(System.out::println);
    }

    @Test
    void buscarPorISBNTest() {
        List<Livro> listaIsbns = livroRepository.findByIsbn("90887-84874");
        listaIsbns.forEach(System.out::println);
    }

    @Test
    void buscarPorTituloAndPrecoTest() {
        BigDecimal preco = BigDecimal.valueOf(305.00);
        String titulo = "Abel Ferreira";
        List<Livro> listaTituloAndPreco = livroRepository.findByTituloAndPreco(titulo, preco);
        listaTituloAndPreco.forEach(System.out::println);
    }

    @Test
    void buscarPorTituloOuPrecoTest() {
        String titulo = "Abel Ferreira";
        String isbn = "90887-84874";
        List<Livro> listaTituloOrIsbn = livroRepository.findByTituloOrIsbn(titulo, isbn);
        listaTituloOrIsbn.forEach(System.out::println);
    }

    @Test
    void buscarLivrosComQueryJPQL() {
        var resultado = livroRepository.listarTodosOrdenadosPorTituloAndPreco();
        resultado.forEach(System.out::println);
    }

    @Test
    void buscarAutoresDosLivros() {
        List<Autor> resultado = livroRepository.listarAutoresDosLivros();
        resultado.forEach(System.out::println);
    }

    @Test
    void buscarTitulosNaoRepetidosDosLivros() {
        List<String> resultado = livroRepository.listarNomesDiferentesLivros();
        resultado.forEach(System.out::println);
    }

    @Test
    void buscarGenerosDeLivrosAutoresBrasileiros() {
        List<String> resultado = livroRepository.listarGenerosAutoresBrasileiros();
        resultado.forEach(System.out::println);
    }

    @Test
    void buscarPorGeneroQueryParamTest() {
        List<Livro> resultado = livroRepository.findByGenero(GeneroLivro.BIOGRAFIA, "dataPublicacao");
        resultado.forEach(System.out::println);
    }

    @Test
    void buscarPorGeneroQueryPosicionalParamTest() {
        List<Livro> resultado = livroRepository
                .findByGeneroParametroPosicianal(GeneroLivro.BIOGRAFIA, "dataPublicacao");
        resultado.forEach(System.out::println);
    }

    @Test
    void deletarPorGeneroTest() {
        livroRepository.deletePorGenero(GeneroLivro.FICCAO);
    }

    @Test
    void updateDataPublicacaoTest() {
        livroRepository.updateDataPublicao(LocalDate.of(2027, 1, 1));
    }

}