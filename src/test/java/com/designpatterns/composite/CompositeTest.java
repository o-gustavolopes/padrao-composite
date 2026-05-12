package com.designpatterns.composite;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CompositeTest {
    @Test
    void arquivoDeveTerNomeETamanho() {
        Arquivo doc = new Arquivo("relatorio.pdf", 250);
        assertEquals("relatorio.pdf", doc.getNome());
        assertEquals(250, doc.getTamanho());
    }

    @Test
    void pastaVaziaDeveTerTamanhoZero() {
        Pasta documentos = new Pasta("Documentos");
        assertEquals("Documentos", documentos.getNome());
        assertEquals(0, documentos.getTamanho());
        assertEquals(0, documentos.getQuantidadeFilhos());
    }

    @Test
    void pastaDeveSomarOsTamanhosDosArquivosDentroDela() {
        Pasta documentos = new Pasta("Documentos");
        documentos.adicionar(new Arquivo("a.txt", 100));
        documentos.adicionar(new Arquivo("b.txt", 200));
        documentos.adicionar(new Arquivo("c.txt", 50));

        assertEquals(350, documentos.getTamanho());
        assertEquals(3, documentos.getQuantidadeFilhos());
    }

    @Test
    void pastaDeveSomarRecursivamenteOTamanhoDeSubpastas() {
        Pasta raiz = new Pasta("Raiz");
        Pasta documentos = new Pasta("Documentos");
        Pasta imagens = new Pasta("Imagens");

        documentos.adicionar(new Arquivo("a.txt", 100));
        documentos.adicionar(new Arquivo("b.txt", 200));
        imagens.adicionar(new Arquivo("foto1.jpg", 500));
        imagens.adicionar(new Arquivo("foto2.jpg", 700));

        raiz.adicionar(documentos);
        raiz.adicionar(imagens);

        assertEquals(1500, raiz.getTamanho());
    }

    @Test
    void deveTratarPastaEArquivoUniformementeComoElementoSistema() {
        IElementoSistema arquivo = new Arquivo("teste.txt", 100);
        IElementoSistema pasta = new Pasta("Pasta");

        assertEquals("teste.txt", arquivo.getNome());
        assertEquals("Pasta", pasta.getNome());
        assertEquals(100, arquivo.getTamanho());
        assertEquals(0, pasta.getTamanho());
    }

    @Test
    void deveRemoverElementoDaPasta() {
        Pasta documentos = new Pasta("Documentos");
        Arquivo a = new Arquivo("a.txt", 100);
        Arquivo b = new Arquivo("b.txt", 200);

        documentos.adicionar(a);
        documentos.adicionar(b);
        assertEquals(2, documentos.getQuantidadeFilhos());
        assertEquals(300, documentos.getTamanho());

        documentos.remover(a);
        assertEquals(1, documentos.getQuantidadeFilhos());
        assertEquals(200, documentos.getTamanho());
    }

    @Test
    void deveSuportarArvoreComMultiplosNiveis() {
        Pasta raiz = new Pasta("Raiz");
        Pasta nivel1 = new Pasta("Nivel1");
        Pasta nivel2 = new Pasta("Nivel2");
        Pasta nivel3 = new Pasta("Nivel3");

        nivel3.adicionar(new Arquivo("profundo.txt", 42));
        nivel2.adicionar(nivel3);
        nivel1.adicionar(nivel2);
        raiz.adicionar(nivel1);

        assertEquals(42, raiz.getTamanho());
    }

    @Test
    void deveSuportarArvoreMistaComArquivosEPastasNoMesmoNivel() {
        Pasta raiz = new Pasta("Raiz");
        Pasta subpasta = new Pasta("Sub");

        subpasta.adicionar(new Arquivo("dentro.txt", 30));
        raiz.adicionar(new Arquivo("solto.txt", 10));
        raiz.adicionar(subpasta);
        raiz.adicionar(new Arquivo("outro.txt", 20));

        assertEquals(60, raiz.getTamanho());
        assertEquals(3, raiz.getQuantidadeFilhos());
    }
}
