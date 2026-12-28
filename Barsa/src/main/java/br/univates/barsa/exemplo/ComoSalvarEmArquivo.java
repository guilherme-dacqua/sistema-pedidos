package br.univates.barsa.exemplo;

import br.univates.barsa.Arquivo;

public class ComoSalvarEmArquivo
{
    public static void main(String[] args)
    {
        Arquivo a = new Arquivo("teste1.txt");
        if (a.abrirEscrita())
        {
            a.escreverLinha("isso é a primeira linha");
            a.escreverLinha("nova linha");
            a.escreverLinha("última linha");
            a.fecharArquivo();
        }
        
        
    }
}
