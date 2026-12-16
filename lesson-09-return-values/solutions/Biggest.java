void main() {
    IO.println(biggest(4, 9, 2));
    IO.println(biggest(7, 3, 7));
}

int biggest(int a, int b, int c) {
    return Math.max(Math.max(a, b), c);
}
