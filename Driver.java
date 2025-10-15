public class Driver {
    public static void main(String[] agrs) {
        DiffieHellman alice=new DiffieHellman(5);
        DiffieHellman bob=new DiffieHellman(7);
        alice.sharedKey(bob);
        bob.sharedKey(alice);
    }
}
