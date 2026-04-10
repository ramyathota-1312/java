class Box {

    int l, b, h;

    Box() {
        l = b = h = 1;
    }

    Box(int x, int y, int z) {
        l = x;
        b = y;
        h = z;
    }

    int volume() {
        return l * b * h;
    }

    public static void main(String args[]) {

        Box b1 = new Box();
        Box b2 = new Box(2,3,4);

        System.out.println(b1.volume());
        System.out.println(b2.volume());
    }
}
