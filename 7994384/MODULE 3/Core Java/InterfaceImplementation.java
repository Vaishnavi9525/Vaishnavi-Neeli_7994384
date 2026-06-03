// Interface
interface Playable {

    // Abstract method
    void play();
}

// Guitar class implementing Playable
class Guitar implements Playable {

    @Override
    public void play() {
        System.out.println("Guitar is playing");
    }
}

// Piano class implementing Playable
class Piano implements Playable {

    @Override
    public void play() {
        System.out.println("Piano is playing");
    }
}

class InterfaceImplementation {
    public static void main(String[] args) {

        // Creating objects
        Guitar guitar = new Guitar();
        Piano piano = new Piano();

        // Calling play() methods
        guitar.play();
        piano.play();
    }
}
