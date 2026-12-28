package br.univates.barsa.exemplo;

import br.univates.barsa.Arquivo;

public class ComoLerDoArquivo
{
    public static void main(String[] args)
    {
        Arquivo a = new Arquivo("teste1.txt");
        if (a.abrirLeitura())
        {
            String s = a.lerLinha();
            while (s != null)
            {
                System.out.println(s);
                s = a.lerLinha();
            }
            a.fecharArquivo();
        }
    }
}
