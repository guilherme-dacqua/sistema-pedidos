package br.univates.barsa.heranca;

public class Classe2 extends Classe1
{
    private int h;

    public Classe2(int h, int a, int x, int w)
    {
        super(a, x, w);
        this.h = h;
    }

    public Classe2(int h)
    {
        super(1, 2, 3);
        this.h = h;
    }
    
    
    
    

    public int getH()
    {
        return h;
    }

    public void setH(int h)
    {
        this.h = h;
    }
    
    
}
