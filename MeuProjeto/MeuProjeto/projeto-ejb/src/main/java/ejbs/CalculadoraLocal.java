package ejbs;

import javax.ejb.Local;

@Local
public interface CalculadoraLocal {
    int somar(int a, int b);
}