class DemoAssignment
{
    public static void main(String []args)
    {
        int x=10;
        int y=x;
        int z=x+y;
        int b =x-5;

        System.out.println("\n x="+x+"\t y="+y+"\t z="+z+"\t b="+b);

        x+=100;
        y*=2;
        b/=5;
        System.out.println("\n x="+x+"\t y="+y+"\t z="+z+"\t b="+b);

    }
}