package br.univates.barsa.exemplopolimorfismo;

public class Triangulo implements FormaGeometrica
{
    private double a;
    private double b;
    private double c;

    public Triangulo(double a, double b, double c)
    {
        if (!Triangulo.isTriangulo( a, b, c ))
        {
            throw new RuntimeException("Lados incorretos");
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }  
    
    public void setLadoA( double a )
    {
        if (Triangulo.isTriangulo( a, b, c ))
        {
            this.a = a;
        }
    }
    
    public void setLadoB( double b )
    {
        if (Triangulo.isTriangulo( a, b, c ))
        {
            this.b = b;
        }
    }
    
    public void setLadoC( double c )
    {
        if (Triangulo.isTriangulo( a, b, c ))
        {
            this.c = c;
        }
    }
    
    public static boolean isTriangulo(double a, double b, double c)
    {
        // falta revogar quando um ou mais de um lado é negativo
        double maior = Math.max( Math.max(a, b), c );
        double soma = a+b+c-maior;
        
        return (soma > maior);
    }
    
    @Override
    public double getArea()
    {
        double sp = (a+b+c)/2;
        double area = Math.sqrt(sp*(sp-a)*(sp-b)*(sp-c));
        return area;
    }
    
    public void aumentarLados( double percentual )
    {
        double multiplicador = 1 + (percentual/100);
        this.a *= multiplicador;
        this.b *= multiplicador;
        this.c *= multiplicador;
    }
    
    public double getLadoA()
    {
        return this.a;
    }

    public double getLadoB()
    {
        return b;
    }

    public double getLadoC()
    {
        return c;
    }
    
    @Override
    public double getPerimetro()
    {
        return a+b+c;
    }
    
}
