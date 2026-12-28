package br.univates.barsa.exemplopolimorfismo;

public class Retangulo implements FormaGeometrica
{
    private double base;
    private double altura;

    public Retangulo(double base, double altura)
    {
        this.base = base;
        this.altura = altura;
    }

    public double getAltura()
    {
        return altura;
    }

    public void setAltura(double altura)
    {
        this.altura = altura;
    }

    public double getBase()
    {
        return base;
    }

    public void setBase(double base)
    {
        this.base = base;
    }

    @Override
    public double getArea()
    {
        return base*altura;
    }

    @Override
    public double getPerimetro()
    {
        return base*2+altura*2;
    }
    
    
    
}
