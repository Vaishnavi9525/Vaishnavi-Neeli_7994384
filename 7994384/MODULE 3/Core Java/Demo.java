class Demo {

    int square(int n) {
        return n * n;
    }

    public static void main(String[] args) {

        Demo obj = new Demo();

        int result = obj.square(5);

        System.out.println("Square = " + result);
    }
}
