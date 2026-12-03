class Datatypee
{
    int a;
    byte b;
    short s;
    long l;
    double d;
    float f;
    boolean bo;
    char c;
    String st;
    public void print()
    {
        System.out.println(a);
        System.out.println(b);
        System.out.println(s);
        System.out.println(l);
        System.out.println(d);
        System.out.println(f);
        System.out.println(bo);
        System.out.println(c);
        System.out.println(st);
    }
    public static void main(String args[])
    {
        Datatypee obj=new Datatypee();
        obj.print();
    }
}
