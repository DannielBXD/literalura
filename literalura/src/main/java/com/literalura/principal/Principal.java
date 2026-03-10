package com.literalura.principal;

import com.literalura.model.*;
import com.literalura.repository.AutorRepository;
import com.literalura.repository.LivroRepository;
import com.literalura.service.ConsumoAPI;
import com.literalura.service.ConverteDados;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class Principal {

    private Scanner leitura = new Scanner(System.in);
    private final String URL_BASE = "https://gutendex.com/books/?search=";

    @Autowired
    private ConsumoAPI consumo;

    @Autowired
    private ConverteDados conversor;

    @Autowired
    private LivroRepository livroRepository;

    @Autowired
    private AutorRepository autorRepository;

    public void exibeMenu() {
        var opcao = -1;
        while (opcao != 0) {
            var menu = """
                    1 - Buscar livro por título
                    2 - Listar livros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos em determinado ano
                    5 - Listar livros em um idioma
                    
                    0 - Sair
                    """;

            System.out.println(menu);
            opcao = leitura.nextInt();
            leitura.nextLine();

            switch (opcao) {
                case 1:
                    buscarLivroWeb();
                    break;
                case 2:
                    listarLivrosRegistrados();
                    break;
                case 3:
                    listarAutoresRegistrados();
                    break;
                case 4:
                    listarAutoresVivosNoAno();
                    break;
                case 5:
                    listarLivrosPorIdioma();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida");
            }
        }
    }

    private void buscarLivroWeb() {
        System.out.println("Digite o nome do livro:");
        var nomeLivro = leitura.nextLine();
        var json = consumo.obterDados(URL_BASE + nomeLivro.replace(" ", "%20"));
        var dadosBusca = conversor.obterDados(json, DadosResposta.class);

        if (dadosBusca.resultados() != null && !dadosBusca.resultados().isEmpty()) {
            DadosLivro dadosLivro = dadosBusca.resultados().get(0);
            DadosAutor dadosAutor = dadosLivro.autores().get(0);

            Autor autor = autorRepository.findByNomeContainingIgnoreCase(dadosAutor.nome())
                    .orElseGet(() -> autorRepository.save(new Autor(
                            dadosAutor.nome(),
                            dadosAutor.anoNascimento(),
                            dadosAutor.anoFalecimento())));

            Livro livro = new Livro(
                    dadosLivro.titulo(),
                    dadosLivro.idiomas().get(0),
                    dadosLivro.downloads(),
                    autor);

            livroRepository.save(livro);
            System.out.println("\n✅ Livro '" + livro.getTitulo() + "' salvo com sucesso no banco de dados!");
        } else {
            System.out.println("Livro não encontrado.");
        }
    }

    private void listarLivrosRegistrados() {
        List<Livro> livros = livroRepository.findAll();
        livros.forEach(l -> System.out.printf("Livro: %s | Autor: %s | Idioma: %s | Downloads: %d\n",
                l.getTitulo(), l.getAutor().getNome(), l.getIdioma(), l.getDownloads()));
    }

    private void listarAutoresRegistrados() {
        List<Autor> autores = autorRepository.findAll();
        autores.forEach(a -> System.out.printf("Autor: %s | Nascimento: %d | Falecimento: %d\n",
                a.getNome(), a.getAnoNascimento(), a.getAnoFalecimento()));
    }

    private void listarAutoresVivosNoAno() {
        System.out.println("Digite o ano:");
        var ano = leitura.nextInt();
        leitura.nextLine();
        List<Autor> autores = autorRepository.autoresVivosNoAno(ano);
        autores.forEach(a -> System.out.println(a.getNome()));
    }

    private void listarLivrosPorIdioma() {
        System.out.println("Digite o idioma (ex: en, pt, fr):");
        var idioma = leitura.nextLine();
        List<Livro> livros = livroRepository.findByIdioma(idioma);
        livros.forEach(l -> System.out.println(l.getTitulo()));
    }
}