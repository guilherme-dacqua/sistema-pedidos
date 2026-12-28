package br.univates.barsa;

public class Util
{
    public static Cpf createCpf( String c )
    {
        Cpf cpf = null;
        try
        {
            cpf = new Cpf(c);
        } 
        catch (InvalidEntryException ex)
        {
            System.out.println("CPF furado");
        }
        return cpf;
    }
    
    
    public static boolean verificarTriangulo(double a, double b, double c)
    {
        double maior = Math.max( Math.max(a, b), c );
        double soma = a+b+c-maior;
        
        return (soma > maior);
    }
    
    public static double calcularArea(double a, double b, double c)
    {
        double sp = (a+b+c)/2;
        double area = Math.sqrt(sp*(sp-a)*(sp-b)*(sp-c));
        return area;
    }
    
    public static int calcularQuantDivisores( int num )
    {
        int quantdiv = 1;
        for (int i = 2; i <= num; i++)
        {
            if (num % i == 0)
            {
                quantdiv ++;
            }
        }
        return quantdiv;
    }
    
    public static boolean verificarPar( int num )
    {
        return (num % 2 == 0);
    }
    
    public static boolean verificarImpar( int num )
    {
        return !verificarPar( num );
    }
    
    public static boolean verificarPrimo( int num )
    {
        return (calcularQuantDivisores( num ) <= 2);
    }
    
    public static double calcularMedia(int[] vetor)
    {
        double soma = 0;
        for (int i = 0; i < vetor.length; i++)
        {
            soma += vetor[i];
        }
        return (soma / vetor.length);
    }

    public static int obterMaior(int[] vetor)
    {
        int maior = vetor[0];
        for (int i = 1; i < vetor.length; i++)
        {
            if (vetor[i] > maior)
            {
                maior = vetor[i];
            }
        }
        return maior;
    }

    public static int obterMenor(int[] vetor)
    {
        int menor = vetor[0];
        for (int i = 1; i < vetor.length; i++)
        {
            if (vetor[i] < menor)
            {
                menor = vetor[i];
            }
        }
        return menor;
    }

    public static double calcularDesvioPadrao(int[] vetor)
    {
        double media = Util.calcularMedia(vetor);
        double soma = 0;
        for (int i = 0; i < vetor.length; i++)
        {
            soma += Math.pow( vetor[i] - media, 2);
        }
        double variancia = (soma / vetor.length);
        return Math.sqrt(variancia);
    }

    public static double calcularDesvioMedio(int[] vetor)
    {
        double media = Util.calcularMedia(vetor);
        double soma = 0;
        for (int i = 0; i < vetor.length; i++)
        {
            soma += Math.abs( vetor[i] - media );
        }
        return (soma / vetor.length);
    }
    
    private static int calcularDigito(String str, int[] peso) {
        int soma = 0;
        for (int indice = str.length() - 1, digito; indice >= 0; indice--) {
            digito = Integer.parseInt(str.substring(indice, indice + 1));
            soma += digito * peso[peso.length - str.length() + indice];
        }
        soma = 11 - soma % 11;
        return soma > 9 ? 0 : soma;
    }

    public static boolean validarCPF(String cpf) {
        cpf = cpf.replaceAll("[^0-9]","");
        if ((cpf == null) || (cpf.length() != 11)) {
            return false;
        }
        int[] pesoCPF = {11, 10, 9, 8, 7, 6, 5, 4, 3, 2};
        Integer digito1 = calcularDigito(cpf.substring(0, 9), pesoCPF);
        Integer digito2 = calcularDigito(cpf.substring(0, 9) + digito1, pesoCPF);
        return cpf.equals(cpf.substring(0, 9) + digito1.toString() + digito2.toString());
    }

    public static boolean validarCNPJ(String cnpj) {
        cnpj = cnpj.replaceAll("[^0-9]","");
        if ((cnpj == null) || (cnpj.length() != 14)) {
            return false;
        }
        int[] pesoCNPJ = {6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};
        Integer digito1 = calcularDigito(cnpj.substring(0, 12), pesoCNPJ);
        Integer digito2 = calcularDigito(cnpj.substring(0, 12) + digito1, pesoCNPJ);
        return cnpj.equals(cnpj.substring(0, 12) + digito1.toString() + digito2.toString());
    }
}
