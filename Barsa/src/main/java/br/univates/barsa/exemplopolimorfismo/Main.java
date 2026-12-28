package br.univates.barsa.exemplopolimorfismo;

public class Main
{
    public static void main(String[] args)
    {
        FormaGeometrica f1 = new Retangulo(5,6);
        FormaGeometrica f2 = new Triangulo(4,5,6);
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    public void exibirArea( FormaGeometrica f )
    {
        
        System.out.println("Área: "+f.getArea());
    }
    
    
    
}
