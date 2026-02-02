interface Drawable {
    void draw();
}

class Circle implements Drawable {
    public void draw() {
        System.out.println("Drawing Circle");
    }
}

class Triangle implements Drawable {
    public void draw() {
        System.out.println("Drawing Triangle");
    }
}
class code49
{
    public static void main(String[]args)
    {
        Circle c = new Circle();
        Triangle t = new Triangle();
        c.draw();
        t.draw();
        
    }
}