import java.math.BigInteger;
import java.util.Random;
public class DiffieHellman {
    private BigInteger k;
    public static final BigInteger p=BigInteger.probablePrime(10,new Random());
    public static final BigInteger a=BigInteger.valueOf((int)(Math.random()*(p.intValue()-1))+1);
    public DiffieHellman(int k) {
        this.k=BigInteger.valueOf(k);
    }
    public BigInteger send() {
        return a.modPow(k,p);
    }
    public void sharedKey(DiffieHellman b) {
        System.out.println(b.send().modPow(k,p));
    }

}